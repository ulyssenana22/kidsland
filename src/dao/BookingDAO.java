package dao;

import model.CartItem;
import model.Customer;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.List;

public class BookingDAO {

    public int createBooking(Connection conn, Customer customer, BigDecimal totalAmount) throws Exception {
        String sql = "INSERT INTO booking (customer_id, booking_date, total_amount, payment_status) VALUES (?, ?, ?, 'completed')";

        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, customer.getCustomerId());
            stmt.setObject(2, LocalDateTime.now());
            stmt.setBigDecimal(3, totalAmount);
            stmt.executeUpdate();

            var keys = stmt.getGeneratedKeys();
            if (keys.next()) {
                return keys.getInt(1);
            }
        }

        throw new RuntimeException("Booking could not be created");
    }

    public void createBookingItems(Connection conn, int bookingId, List<CartItem> items, double discountPercentage) throws Exception {
        String sql = """
                INSERT INTO booking_item
                (booking_id, ride_id, ride_date, quantity, unit_price, discount_amount, subtotal)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            for (CartItem item : items) {
                stmt.setInt(1, bookingId);
                stmt.setInt(2, item.getRideOption().getRide().getRideId());
                stmt.setDate(3, Date.valueOf(item.getRideOption().getAvailableDate()));
                stmt.setInt(4, item.getQuantity());
                stmt.setBigDecimal(5, item.getRideOption().getRide().getBasePrice());
                stmt.setBigDecimal(6, item.getDiscountAmount(discountPercentage));
                stmt.setBigDecimal(7, item.getSubtotal(discountPercentage));
                stmt.addBatch();
            }

            stmt.executeBatch();
        }
    }

    public void decrementAvailability(Connection conn, List<CartItem> items) throws Exception {
        String sql = """
                UPDATE ride_availability
                SET available_spots = available_spots - ?
                WHERE ride_id = ?
                  AND available_date = ?
                  AND time_slot = ?
                  AND available_spots >= ?
                """;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            for (CartItem item : items) {
                stmt.setInt(1, item.getQuantity());
                stmt.setInt(2, item.getRideOption().getRide().getRideId());
                stmt.setDate(3, Date.valueOf(item.getRideOption().getAvailableDate()));
                stmt.setTime(4, java.sql.Time.valueOf(item.getRideOption().getTimeSlot()));
                stmt.setInt(5, item.getQuantity());
                stmt.addBatch();
            }

            stmt.executeBatch();
        }
    }
}
