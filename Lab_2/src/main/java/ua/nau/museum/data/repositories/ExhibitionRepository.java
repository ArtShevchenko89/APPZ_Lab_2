package ua.nau.museum.data.repositories;

import ua.nau.museum.data.DataContext;
import ua.nau.museum.data.entities.Exhibition;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ExhibitionRepository {
    private final DataContext ctx;

    public ExhibitionRepository(DataContext ctx) {
        this.ctx = ctx;
    }

    public List<Exhibition> findAll() {
        return ctx.getExhibitions();
    }

    public Optional<Exhibition> findById(int id) {
        return ctx.getExhibitions().stream().filter(e -> e.getId() == id).findFirst();
    }

    public List<Exhibition> findOpenOn(DayOfWeek day, int hour) {
        return ctx.getExhibitions().stream()
                .filter(e -> e.getDaysOpen().contains(day) && hour >= e.getOpenFromHour() && hour < e.getOpenToHour())
                .collect(Collectors.toList());
    }
}
