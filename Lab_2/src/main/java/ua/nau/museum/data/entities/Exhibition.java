package ua.nau.museum.data.entities;

import java.time.DayOfWeek;
import java.util.Set;

public class Exhibition {
    private final int id;
    private String name;
    private String theme;
    private String audience;
    private double pricePerHour;
    private int openFromHour; // 0-23
    private int openToHour;   // 0-23
    private Set<DayOfWeek> daysOpen;

    public Exhibition(int id, String name, String theme, String audience,
                      double pricePerHour, int openFromHour, int openToHour, Set<DayOfWeek> daysOpen) {
        this.id = id;
        this.name = name;
        this.theme = theme;
        this.audience = audience;
        this.pricePerHour = pricePerHour;
        this.openFromHour = openFromHour;
        this.openToHour = openToHour;
        this.daysOpen = daysOpen;
    }

    public int getId() { return id; }
    public String getName() {
        return name;
    }

    public String getTheme() {
        return theme;
    }

    public String getAudience() {
        return audience;
    }

    public double getPricePerHour() {
        return pricePerHour;
    }

    public int getOpenFromHour() {
        return openFromHour;
    }

    public int getOpenToHour() {
        return openToHour;
    }

    public Set<DayOfWeek> getDaysOpen() {
        return daysOpen;
    }

    @Override
    public String toString() {
        return String.format("#%d %s [%s] — %s, %.2f €/hour, %02d:00-%02d:00",
                id, name, theme, audience, pricePerHour, openFromHour, openToHour);
    }
}
