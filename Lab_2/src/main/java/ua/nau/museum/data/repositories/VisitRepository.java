package ua.nau.museum.data.repositories;

import ua.nau.museum.data.DataContext;
import ua.nau.museum.data.entities.Visit;

import java.util.List;

public class VisitRepository {
    private final DataContext ctx;

    public VisitRepository(DataContext ctx) {
        this.ctx = ctx;
    }

    public void add(Visit v) {
        ctx.getVisits().add(v);
    }

    public List<Visit> findAll() {
        return ctx.getVisits();
    }
}
