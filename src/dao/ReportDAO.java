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
