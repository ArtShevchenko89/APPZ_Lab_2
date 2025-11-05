package ua.nau.museum.data;

import ua.nau.museum.data.entities.Exhibition;
import ua.nau.museum.data.entities.Excursion;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.*;

public class DataContext {
    private final List<Exhibition> exhibitions = new ArrayList<>();
    private final List<ua.nau.museum.data.entities.Visit> visits = new ArrayList<>();
    private final List<Excursion> excursions = new ArrayList<>();

    public DataContext() {
        seed();
    }

    private void seed() {
        exhibitions.add(new Exhibition(1, "History of Aviation", "Technology", "Adults",
                6.0, 10, 18, EnumSet.of(DayOfWeek.MONDAY, DayOfWeek.WEDNESDAY, DayOfWeek.FRIDAY, DayOfWeek.SATURDAY)));
        exhibitions.add(new Exhibition(2, "Dinosaurs for Kids", "Paleontology", "Kids",
                4.0, 9, 17, EnumSet.of(DayOfWeek.TUESDAY, DayOfWeek.THURSDAY, DayOfWeek.SATURDAY, DayOfWeek.SUNDAY)));
        exhibitions.add(new Exhibition(3, "Modern Art", "Art", "All",
                5.5, 11, 20, EnumSet.of(DayOfWeek.WEDNESDAY, DayOfWeek.THURSDAY, DayOfWeek.FRIDAY, DayOfWeek.SUNDAY)));

        // Дві заплановані екскурсії
        excursions.add(new Excursion(Excursion.Type.PLANNED, List.of(1,3), "Anna",
                LocalDate.now().plusDays(3), 2, 12, 25.0, 6.0 + 5.5));
        excursions.add(new Excursion(Excursion.Type.PLANNED, List.of(2), "Oleh",
                LocalDate.now().plusDays(5), 1, 10, 20.0, 4.0));
    }

    public List<Exhibition> getExhibitions() {
        return exhibitions;
    }

    public List<ua.nau.museum.data.entities.Visit> getVisits() {
        return visits;
    }

    public List<Excursion> getExcursions() {
        return excursions;
    }
}
