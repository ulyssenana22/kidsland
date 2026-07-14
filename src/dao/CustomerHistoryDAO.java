package dao;

import model.CustomerTransaction;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CustomerHistoryDAO {

    public List<CustomerTransaction> findTransactionsByCustomerId(int customerId) {
        List<CustomerTransaction> transactions = new ArrayList<>();

        String sql = """
                SELECT b.booking_id, b.booking_date, b.total_amount, b.payment_status,
                       GROUP_CONCAT(CONCAT(r.name, ' x', bi.quantity) SEPARATOR ', ') AS rides_summary
                FROM booking b
                LEFT JOIN booking_item bi ON b.booking_id = bi.booking_id
                LEFT JOIN ride r ON bi.ride_id = r.ride_id
                WHERE b.customer_id = ?
                GROUP BY b.booking_id, b.booking_date, b.total_amount, b.payment_status
                ORDER BY b.booking_date DESC
                """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, customerId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                transactions.add(new CustomerTransaction(
                        rs.getInt("booking_id"),
                        rs.getTimestamp("booking_date").toLocalDateTime(),
                        rs.getBigDecimal("total_amount"),
                        rs.getString("payment_status"),
                        rs.getString("rides_summary") == null ? "No ride details" : rs.getString("rides_summary")
                ));
            }

        } catch (Exception e) {
            throw new RuntimeException("Could not load customer transactions", e);
        }

        return transactions;
    }
}
