package ua.nau.museum.business.services;

import ua.nau.museum.data.entities.Exhibition;
import ua.nau.museum.data.repositories.ExhibitionRepository;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Optional;

public class ExhibitionService {
    private final ExhibitionRepository repo;

    public ExhibitionService(ExhibitionRepository repo) {
        this.repo = repo;
    }

    public List<Exhibition> listAll() {
        return repo.findAll();
    }

    public Optional<Exhibition> get(int id) { return
            repo.findById(id);
    }

    public List<Exhibition> listOpenOn(DayOfWeek day, int hour) {
        return repo.findOpenOn(day, hour);
    }
}
