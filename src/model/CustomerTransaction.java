package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CustomerTransaction {
    private int bookingId;
    private LocalDateTime bookingDate;
    private BigDecimal totalAmount;
    private String paymentStatus;
    private String ridesSummary;

    public CustomerTransaction(int bookingId, LocalDateTime bookingDate, BigDecimal totalAmount,
                               String paymentStatus, String ridesSummary) {
        this.bookingId = bookingId;
        this.bookingDate = bookingDate;
        this.totalAmount = totalAmount;
        this.paymentStatus = paymentStatus;
        this.ridesSummary = ridesSummary;
    }

    public int getBookingId() { return bookingId; }

    public String getReference() {
        return String.format("KL-2026-%05d", bookingId);
    }

    public LocalDateTime getBookingDate() { return bookingDate; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public String getPaymentStatus() { return paymentStatus; }
    public String getRidesSummary() { return ridesSummary; }
}
