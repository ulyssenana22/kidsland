package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class RideAvailability {
    private int availabilityId;
    private Ride ride;
    private LocalDate availableDate;
    private LocalTime timeSlot;
    private int availableSpots;

    public RideAvailability() {}

    public RideAvailability(int availabilityId, Ride ride, LocalDate availableDate,
                            LocalTime timeSlot, int availableSpots) {
        this.availabilityId = availabilityId;
        this.ride = ride;
        this.availableDate = availableDate;
        this.timeSlot = timeSlot;
        this.availableSpots = availableSpots;
    }

    public int getAvailabilityId() { return availabilityId; }
    public void setAvailabilityId(int availabilityId) { this.availabilityId = availabilityId; }

    public Ride getRide() { return ride; }
    public void setRide(Ride ride) { this.ride = ride; }

    public LocalDate getAvailableDate() { return availableDate; }
    public void setAvailableDate(LocalDate availableDate) { this.availableDate = availableDate; }

    public LocalTime getTimeSlot() { return timeSlot; }
    public void setTimeSlot(LocalTime timeSlot) { this.timeSlot = timeSlot; }

    public int getAvailableSpots() { return availableSpots; }
    public void setAvailableSpots(int availableSpots) { this.availableSpots = availableSpots; }
}
