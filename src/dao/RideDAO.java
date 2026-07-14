package dao;

import model.Ride;
import model.RideOption;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class RideDAO {

    public List<String> findRideTypes() {
        List<String> types = new ArrayList<>();
        String sql = "SELECT DISTINCT type FROM ride WHERE status = 'active' ORDER BY type";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                types.add(rs.getString("type"));
            }

        } catch (Exception e) {
            throw new RuntimeException("Could not load ride types", e);
        }

        return types;
    }

    public List<RideOption> findAvailableRides(String type, java.time.LocalDate date, Integer customerHeightCm) {
        List<RideOption> rides = new ArrayList<>();

        String sql = """
                SELECT r.ride_id, r.name, r.description, r.type, r.min_height_cm,
                       r.max_capacity, r.duration_minutes, r.base_price, r.status, r.image_path,
                       ra.available_date, ra.time_slot, ra.available_spots
                FROM ride r
                JOIN ride_availability ra ON r.ride_id = ra.ride_id
                WHERE r.status = 'active'
                  AND ra.available_date = ?
                  AND ra.available_spots > 0
                  AND (? = 'All' OR r.type = ?)
                  AND (? IS NULL OR r.min_height_cm <= ?)
                ORDER BY r.type, r.name, ra.time_slot
                """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDate(1, Date.valueOf(date));
            stmt.setString(2, type);
            stmt.setString(3, type);

            if (customerHeightCm == null) {
                stmt.setNull(4, java.sql.Types.INTEGER);
                stmt.setNull(5, java.sql.Types.INTEGER);
            } else {
                stmt.setInt(4, customerHeightCm);
                stmt.setInt(5, customerHeightCm);
            }

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Ride ride = new Ride(
                        rs.getInt("ride_id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getString("type"),
                        rs.getInt("min_height_cm"),
                        rs.getInt("max_capacity"),
                        rs.getInt("duration_minutes"),
                        rs.getBigDecimal("base_price"),
                        rs.getString("status"),
                        rs.getString("image_path")
                );

                rides.add(new RideOption(
                        ride,
                        rs.getDate("available_date").toLocalDate(),
                        rs.getTime("time_slot").toLocalTime(),
                        rs.getInt("available_spots")
                ));
            }

        } catch (Exception e) {
            throw new RuntimeException("Could not load available rides", e);
        }

        return rides;
    }
}
