package ua.nau.museum.data.repositories;

import ua.nau.museum.data.DataContext;
import ua.nau.museum.data.entities.Excursion;

import java.util.List;
import java.util.stream.Collectors;

public class ExcursionRepository {
    private final DataContext ctx;

    public ExcursionRepository(DataContext ctx) {
        this.ctx = ctx;
    }

    public void add(Excursion e) {
        ctx.getExcursions().add(e);
    }

    public List<Excursion> findPlanned() {
        return ctx.getExcursions().stream().filter(e -> e.getType() == Excursion.Type.PLANNED).collect(Collectors.toList());
    }

    public List<Excursion> findAll() {
        return ctx.getExcursions();
    }
}
