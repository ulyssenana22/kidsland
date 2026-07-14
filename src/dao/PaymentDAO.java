package dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDateTime;

public class PaymentDAO {

    public void createPayment(Connection conn, int bookingId, BigDecimal amount, String paymentMethod) throws Exception {
        String sql = "INSERT INTO payment (booking_id, amount, payment_method, payment_date, status) VALUES (?, ?, ?, ?, 'success')";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, bookingId);
            stmt.setBigDecimal(2, amount);
            stmt.setString(3, paymentMethod);
            stmt.setObject(4, LocalDateTime.now());
            stmt.executeUpdate();
        }
    }
}
