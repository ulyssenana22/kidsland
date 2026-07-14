package dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.LinkedHashMap;
import java.util.Map;

public class ReportDAO {

    public int countActiveRides() {
        return queryInt("SELECT COUNT(*) FROM ride WHERE status = 'active'");
    }

    public int countBookings() {
        return queryInt("SELECT COUNT(*) FROM booking");
    }

    public int countCustomers() {
        return queryInt("SELECT COUNT(*) FROM customer");
    }

    public int countPendingBookings() {
        return queryInt("SELECT COUNT(*) FROM booking WHERE payment_status = 'pending'");
    }

    public BigDecimal totalRevenue() {
        String sql = "SELECT COALESCE(SUM(amount), 0) FROM payment WHERE status = 'success'";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                return rs.getBigDecimal(1);
            }

        } catch (Exception e) {
            throw new RuntimeException("Could not calculate revenue", e);
        }

        return BigDecimal.ZERO;
    }

    public Map<String, Integer> mostPopularRides() {
        Map<String, Integer> result = new LinkedHashMap<>();

        String sql = """
                SELECT r.name, COALESCE(SUM(bi.quantity), 0) AS tickets_sold
                FROM ride r
                LEFT JOIN booking_item bi ON r.ride_id = bi.ride_id
                GROUP BY r.ride_id, r.name
                ORDER BY tickets_sold DESC
                LIMIT 5
                """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                result.put(rs.getString("name"), rs.getInt("tickets_sold"));
            }

        } catch (Exception e) {
            throw new RuntimeException("Could not load popular rides", e);
        }

        return result;
    }

    public Map<String, BigDecimal> revenueByDay() {
        Map<String, BigDecimal> result = new LinkedHashMap<>();

        String sql = """
                SELECT DATE(payment_date) AS payment_day, COALESCE(SUM(amount), 0) AS revenue
                FROM payment
                WHERE status = 'success'
                GROUP BY DATE(payment_date)
                ORDER BY payment_day DESC
                LIMIT 7
                """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                result.put(rs.getString("payment_day"), rs.getBigDecimal("revenue"));
            }

        } catch (Exception e) {
            throw new RuntimeException("Could not load revenue by day", e);
        }

        return result;
    }

    public Map<String, BigDecimal> customerActivity() {
        Map<String, BigDecimal> result = new LinkedHashMap<>();

        String sql = """
                SELECT c.name, COALESCE(SUM(b.total_amount), 0) AS total_spent
                FROM customer c
                LEFT JOIN booking b ON c.customer_id = b.customer_id
                GROUP BY c.customer_id, c.name
                ORDER BY total_spent DESC
                LIMIT 5
                """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                result.put(rs.getString("name"), rs.getBigDecimal("total_spent"));
            }

        } catch (Exception e) {
            throw new RuntimeException("Could not load customer activity", e);
        }

        return result;
    }

    private int queryInt(String sql) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            throw new RuntimeException("Could not execute query", e);
        }

        return 0;
    }
}
