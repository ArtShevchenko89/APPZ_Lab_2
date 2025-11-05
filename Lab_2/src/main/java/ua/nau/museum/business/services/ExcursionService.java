package ua.nau.museum.business.services;

import ua.nau.museum.data.entities.Excursion;
import ua.nau.museum.data.entities.Exhibition;
import ua.nau.museum.data.repositories.ExcursionRepository;

import java.time.LocalDate;
import java.util.List;

public class ExcursionService {
    private final ExcursionRepository repo;

    public ExcursionService(ExcursionRepository repo) {
        this.repo = repo;
    }

    public List<Excursion> listPlanned() {
        return repo.findPlanned();
    }

    public Excursion createCustom(List<Exhibition> exhibitions, String guide, LocalDate date,
                                  int durationHours, int participants) {
        if (durationHours <= 0) throw new IllegalArgumentException("Duration must be positive");
        if (participants <= 0) throw new IllegalArgumentException("Participants must be positive");
        double priceSum = exhibitions.stream().mapToDouble(Exhibition::getPricePerHour).sum();
        Excursion e = new Excursion(Excursion.Type.CUSTOM,
                exhibitions.stream().map(Exhibition::getId).toList(),
                guide, date, durationHours, participants, 30.0, priceSum);
        repo.add(e);
        return e;
    }
}
