package com.example.productivity_tracker_for_entrepreneurs.model;
import java.time.*;
public class TimeEntry {

    private LocalDateTime debut;
    private LocalDateTime fin;

    public TimeEntry(LocalDateTime debut, LocalDateTime fin) {
        this.debut = debut;
        this.fin = fin;
    }

    public long getMinutes() {
        return Duration.between(debut, fin).toMinutes();
    }
}
