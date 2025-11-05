package ua.nau.museum.business.services;

import ua.nau.museum.data.entities.Exhibition;
import ua.nau.museum.data.entities.Visit;
import ua.nau.museum.data.repositories.VisitRepository;

import java.time.LocalDate;

public class VisitService {
    private final VisitRepository repo;

    public VisitService(VisitRepository repo) { this.repo = repo; }

    public Visit createVisit(Exhibition exhibition, LocalDate date, int hours) {
        if (hours <= 0) throw new IllegalArgumentException("Duration must be positive");
        Visit v = new Visit(exhibition.getId(), date, hours, exhibition.getPricePerHour());
        repo.add(v);
        return v;
    }
}
