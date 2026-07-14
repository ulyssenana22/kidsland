package dao;

import model.ChildMember;
import model.MemberCustomer;
import model.RegularMember;
import model.SeniorMember;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;

public class MemberDAO {
    public MemberCustomer findByEmailAndPassword(String email, String passwordHash) {
        String sql = """
                SELECT c.customer_id, c.name, c.email, c.phone,
                       m.member_id, m.password_hash, m.member_type, m.join_date
                FROM customer c
                JOIN member m ON c.customer_id = m.customer_id
                WHERE c.email = ? AND m.password_hash = ?
                """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            stmt.setString(2, passwordHash);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                int customerId = rs.getInt("customer_id");
                int memberId = rs.getInt("member_id");
                String name = rs.getString("name");
                String mail = rs.getString("email");
                String phone = rs.getString("phone");
                String hash = rs.getString("password_hash");
                String type = rs.getString("member_type");
                LocalDate joinDate = rs.getDate("join_date").toLocalDate();

                return switch (type) {
                    case "senior" -> new SeniorMember(customerId, memberId, name, mail, phone, hash, joinDate);
                    case "child" -> new ChildMember(customerId, memberId, name, mail, phone, hash, joinDate);
                    default -> new RegularMember(customerId, memberId, name, mail, phone, hash, joinDate);
                };
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
