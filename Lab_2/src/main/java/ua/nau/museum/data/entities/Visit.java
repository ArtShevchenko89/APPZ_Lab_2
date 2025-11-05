package ua.nau.museum.data.entities;

import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicInteger;

public class Visit {
    private static final AtomicInteger SEQ = new AtomicInteger(1);
    private final int id;
    private final int exhibitionId;
    private final LocalDate date;
    private final int durationHours;
    private final double pricePerHour;

    public Visit(int exhibitionId, LocalDate date, int durationHours, double pricePerHour) {
        this.id = SEQ.getAndIncrement();
        this.exhibitionId = exhibitionId;
        this.date = date;
        this.durationHours = durationHours;
        this.pricePerHour = pricePerHour;
    }

    public int getId() {
        return id;
    }

    public int getExhibitionId() {
        return exhibitionId;
    }

    public LocalDate getDate() {
        return date;
    }

    public int getDurationHours() {
        return durationHours;
    }

    public double totalCost() {
        return durationHours * pricePerHour;
    }

    @Override
    public String toString() {
        return String.format("Visit #%d -> exhibition %d on %s for %d h, cost %.2f €",
                id, exhibitionId, date, durationHours, totalCost());
    }
}
