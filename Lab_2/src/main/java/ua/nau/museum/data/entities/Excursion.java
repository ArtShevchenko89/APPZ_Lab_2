package ua.nau.museum.data.entities;

import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Excursion {
    public enum Type { PLANNED, CUSTOM }

    private static final AtomicInteger SEQ = new AtomicInteger(1);

    private final int id;
    private final Type type;
    private final List<Integer> exhibitionIds;
    private final String guide;
    private final LocalDate date;
    private final int durationHours;
    private final int participants;
    private final double baseGuideFee;
    private final double pricePerHourSum;

    public Excursion(Type type, List<Integer> exhibitionIds, String guide, LocalDate date,
                     int durationHours, int participants, double baseGuideFee, double pricePerHourSum) {
        this.id = SEQ.getAndIncrement();
        this.type = type;
        this.exhibitionIds = exhibitionIds;
        this.guide = guide;
        this.date = date;
        this.durationHours = durationHours;
        this.participants = participants;
        this.baseGuideFee = baseGuideFee;
        this.pricePerHourSum = pricePerHourSum;
    }

    public int getId() { return id; }
    public Type getType() { return type; }
    public List<Integer> getExhibitionIds() { return exhibitionIds; }
    public String getGuide() { return guide; }
    public LocalDate getDate() { return date; }
    public int getDurationHours() { return durationHours; }
    public int getParticipants() { return participants; }

    public double totalCost() {
        // Simple rule: guide fee + sum(pricePerHour)*duration + 2 € per participant for headsets
        return baseGuideFee + pricePerHourSum * durationHours + (participants * 2.0);
    }

    @Override
    public String toString() {
        return String.format("Excursion #%d [%s] on %s, %dh, %d ppl, cost %.2f €",
                id, type, date, durationHours, participants, totalCost());
    }
}
