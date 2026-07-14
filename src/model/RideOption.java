package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class RideOption {
    private Ride ride;
    private LocalDate availableDate;
    private LocalTime timeSlot;
    private int availableSpots;

    public RideOption(Ride ride, LocalDate availableDate, LocalTime timeSlot, int availableSpots) {
        this.ride = ride;
        this.availableDate = availableDate;
        this.timeSlot = timeSlot;
        this.availableSpots = availableSpots;
    }

    public Ride getRide() { return ride; }
    public LocalDate getAvailableDate() { return availableDate; }
    public LocalTime getTimeSlot() { return timeSlot; }
    public int getAvailableSpots() { return availableSpots; }
}
