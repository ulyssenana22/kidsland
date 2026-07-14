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
                 Ride ride = mapRide(rs);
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

    public List<Ride> findAllRides() {
        List<Ride> rides = new ArrayList<>();
        String sql = "SELECT * FROM ride ORDER BY ride_id";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                rides.add(mapRide(rs));
            }

        } catch (Exception e) {
            throw new RuntimeException("Could not load rides", e);
        }

        return rides;
    }

    public void insertRide(Ride ride) {
        String sql = """
                INSERT INTO ride
                (name, description, type, min_height_cm, max_capacity, duration_minutes, base_price, status, image_path)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            fillRideStatement(stmt, ride, false);
            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException("Could not add ride", e);
        }
    }

    public void updateRide(Ride ride) {
        String sql = """
                UPDATE ride
                SET name = ?, description = ?, type = ?, min_height_cm = ?, max_capacity = ?,
                    duration_minutes = ?, base_price = ?, status = ?, image_path = ?
                WHERE ride_id = ?
                """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            fillRideStatement(stmt, ride, true);
            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException("Could not update ride", e);
        }
    }

    public void deleteRide(int rideId) {
        String deleteSql = "DELETE FROM ride WHERE ride_id = ?";
        String closeSql = "UPDATE ride SET status = 'closed' WHERE ride_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(deleteSql)) {

            stmt.setInt(1, rideId);
            stmt.executeUpdate();

        } catch (Exception hardDeleteFailed) {
            try (Connection conn = DatabaseConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(closeSql)) {
                stmt.setInt(1, rideId);
                stmt.executeUpdate();
            } catch (Exception softDeleteFailed) {
                throw new RuntimeException("Could not delete or close ride", softDeleteFailed);
            }
        }
    }

    private Ride mapRide(ResultSet rs) throws Exception {
        return new Ride(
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
    }

    private void fillRideStatement(PreparedStatement stmt, Ride ride, boolean includeId) throws Exception {
        stmt.setString(1, ride.getName());
        stmt.setString(2, ride.getDescription());
        stmt.setString(3, ride.getType());
        stmt.setInt(4, ride.getMinHeightCm());
        stmt.setInt(5, ride.getMaxCapacity());
        stmt.setInt(6, ride.getDurationMinutes());
        stmt.setBigDecimal(7, ride.getBasePrice());
        stmt.setString(8, ride.getStatus());
        stmt.setString(9, ride.getImagePath());

        if (includeId) {
            stmt.setInt(10, ride.getRideId());
        }
    }
}
