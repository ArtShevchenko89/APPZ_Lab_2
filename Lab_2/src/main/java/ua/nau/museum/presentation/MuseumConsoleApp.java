package ua.nau.museum.presentation;

import ua.nau.museum.business.services.ExcursionService;
import ua.nau.museum.business.services.ExhibitionService;
import ua.nau.museum.business.services.VisitService;
import ua.nau.museum.data.DataContext;
import ua.nau.museum.data.entities.Excursion;
import ua.nau.museum.data.entities.Exhibition;
import ua.nau.museum.data.repositories.ExcursionRepository;
import ua.nau.museum.data.repositories.ExhibitionRepository;
import ua.nau.museum.data.repositories.VisitRepository;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class MuseumConsoleApp {

    private final ExhibitionService exhibitionService;
    private final VisitService visitService;
    private final ExcursionService excursionService;

    public MuseumConsoleApp() {
        DataContext ctx = new DataContext();
        exhibitionService = new ExhibitionService(new ExhibitionRepository(ctx));
        visitService = new VisitService(new VisitRepository(ctx));
        excursionService = new ExcursionService(new ExcursionRepository(ctx));
    }

    public void run() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== МУЗЕЙНА КОНСОЛЬ ===");
            System.out.println("1. Переглянути всі експозиції");
            System.out.println("2. Показати відкриті експозиції (день, година)");
            System.out.println("3. Запланувати індивідуальний візит");
            System.out.println("4. Переглянути заплановані екскурсії");
            System.out.println("5. Створити індивідуальну екскурсію");
            System.out.println("0. Вийти");
            System.out.print("Ваш вибір: ");
            int c = safeInt(sc);
            switch (c) {
                case 1 -> listExhibitions();
                case 2 -> listOpen(sc);
                case 3 -> planVisit(sc);
                case 4 -> listPlanned();
                case 5 -> createCustom(sc);
                case 0 -> { System.out.println("До побачення!"); return; }
                default -> System.out.println("Невірний вибір, спробуйте ще раз.");
            }
        }
    }

    private void listExhibitions() {
        exhibitionService.listAll().forEach(System.out::println);
    }

    private void listOpen(Scanner sc) {
        System.out.print("Введіть день (1=Пн..7=Нд): ");
        int d = safeInt(sc);
        System.out.print("Введіть годину (0-23): ");
        int h = safeInt(sc);
        DayOfWeek day = DayOfWeek.of(Math.max(1, Math.min(7, d)));
        System.out.println("Відкриті експозиції:");
        exhibitionService.listOpenOn(day, h).forEach(System.out::println);
    }

    private void planVisit(Scanner sc) {
        listExhibitions();
        System.out.print("ID експозиції: ");
        int id = safeInt(sc);
        Optional<Exhibition> ex = exhibitionService.get(id);
        if (ex.isEmpty()) {
            System.out.println("Експозицію не знайдено.");
            return;
        }
        System.out.print("Дата (РРРР-ММ-ДД): ");
        LocalDate date = LocalDate.parse(sc.next());
        System.out.print("Тривалість у годинах: ");
        int hours = safeInt(sc);
        var v = visitService.createVisit(ex.get(), date, hours);
        System.out.println("Створено візит:");
        System.out.println(v);
    }

    private void listPlanned() {
        List<Excursion> list = excursionService.listPlanned();
        if (list.isEmpty()) System.out.println("Немає запланованих екскурсій.");
        else {
            System.out.println("Список запланованих екскурсій:");
            list.forEach(System.out::println);
        }
    }

    private void createCustom(Scanner sc) {
        listExhibitions();
        System.out.print("Введіть ID експозицій через кому: ");
        String[] parts = sc.next().split(",");
        List<Exhibition> chosen = new ArrayList<>();
        for (String p : parts) {
            try {
                int id = Integer.parseInt(p.trim());
                exhibitionService.get(id).ifPresent(chosen::add);
            } catch (NumberFormatException ignored) {}
        }
        if (chosen.isEmpty()) {
            System.out.println("Не вибрано жодної коректної експозиції.");
            return;
        }
        System.out.print("Ім'я гіда: ");
        String guide = sc.next();
        System.out.print("Дата (РРРР-ММ-ДД): ");
        LocalDate date = LocalDate.parse(sc.next());
        System.out.print("Тривалість у годинах: ");
        int h = safeInt(sc);
        System.out.print("Кількість учасників: ");
        int ppl = safeInt(sc);
        var e = excursionService.createCustom(chosen, guide, date, h, ppl);
        System.out.println("Створено індивідуальну екскурсію:");
        System.out.println(e);
    }

    private int safeInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print("Введіть число: ");
        }
        return sc.nextInt();
    }
}
