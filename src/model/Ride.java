package model;

import java.math.BigDecimal;

public class Ride {
    private int rideId;
    private String name;
    private String description;
    private String type;
    private int minHeightCm;
    private int maxCapacity;
    private int durationMinutes;
    private BigDecimal basePrice;
    private String status;
    private String imagePath;

    public Ride() {}

    public Ride(int rideId, String name, String description, String type, int minHeightCm,
                int maxCapacity, int durationMinutes, BigDecimal basePrice,
                String status, String imagePath) {
        this.rideId = rideId;
        this.name = name;
        this.description = description;
        this.type = type;
        this.minHeightCm = minHeightCm;
        this.maxCapacity = maxCapacity;
        this.durationMinutes = durationMinutes;
        this.basePrice = basePrice;
        this.status = status;
        this.imagePath = imagePath;
    }

    public int getRideId() { return rideId; }
    public void setRideId(int rideId) { this.rideId = rideId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public int getMinHeightCm() { return minHeightCm; }
    public void setMinHeightCm(int minHeightCm) { this.minHeightCm = minHeightCm; }

    public int getMaxCapacity() { return maxCapacity; }
    public void setMaxCapacity(int maxCapacity) { this.maxCapacity = maxCapacity; }

    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }

    public BigDecimal getBasePrice() { return basePrice; }
    public void setBasePrice(BigDecimal basePrice) { this.basePrice = basePrice; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
}
