package dao;

import model.GuestCustomer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class CustomerDAO {

    public GuestCustomer createGuest(String name, String email, String phone) {
        String sql = "INSERT INTO customer (name, email, phone, customer_type) VALUES (?, ?, ?, 'guest')";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setString(3, phone);
            stmt.executeUpdate();

            ResultSet keys = stmt.getGeneratedKeys();

            if (keys.next()) {
                return new GuestCustomer(keys.getInt(1), name, email, phone);
            }

        } catch (Exception e) {
            throw new RuntimeException("Could not create guest customer. Try another email.", e);
        }

        throw new RuntimeException("Guest customer could not be created");
    }
}
