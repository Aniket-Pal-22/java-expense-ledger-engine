import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LedgerCrudDemo {
    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "Rohit";
        String password = "YOUR_PASSWORD";

        String existsSql = "SELECT COUNT(*) FROM users WHERE user_id = ?";
        String insertSql = "INSERT INTO users (user_id, full_name, email, monthly_budget) VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            int count = 0;
            try (PreparedStatement checkPs = conn.prepareStatement(existsSql)) {
                checkPs.setInt(1, 2);
                try (ResultSet rs = checkPs.executeQuery()) {
                    if (rs.next()) {
                        count = rs.getInt(1);
                    }
                }
            }

            if (count == 0) {
                try (PreparedStatement insertPs = conn.prepareStatement(insertSql)) {
                    insertPs.setInt(1, 2);
                    insertPs.setString(2, "Ananya");
                    insertPs.setString(3, "ananya@example.com");
                    insertPs.setDouble(4, 8000.00);
                    int rows = insertPs.executeUpdate();
                    System.out.println("Inserted rows: " + rows);
                }
            } else {
                System.out.println("User ID 2 already exists; skipping insert.");
            }

            printUsers(conn);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void printUsers(Connection conn) throws SQLException {
        String sql = "SELECT user_id, full_name, email, monthly_budget FROM users ORDER BY user_id";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int userId = rs.getInt("user_id");
                String fullName = rs.getString("full_name");
                String email = rs.getString("email");
                double monthlyBudget = rs.getDouble("monthly_budget");

                System.out.println(userId + " | " + fullName + " | " + email + " | " + monthlyBudget);
            }
        }
    }
}