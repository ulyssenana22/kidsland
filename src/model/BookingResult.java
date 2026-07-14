package model;

import java.math.BigDecimal;

public class BookingResult {
    private int bookingId;
    private BigDecimal amount;
    private String status;

    public BookingResult(int bookingId, BigDecimal amount, String status) {
        this.bookingId = bookingId;
        this.amount = amount;
        this.status = status;
    }

    public int getBookingId() { return bookingId; }

    public String getReference() {
        return String.format("KL-2026-%05d", bookingId);
    }

    public BigDecimal getAmount() { return amount; }
    public String getStatus() { return status; }
}
