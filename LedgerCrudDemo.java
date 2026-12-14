
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LedgerCrudDemo {
    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "Rohit";
        String password = "YOUR_PASSWORD";

        String insertSql = "INSERT INTO users (user_id, full_name, email, monthly_budget) VALUES (?, ?, ?, ?)";
        String selectSql = "SELECT user_id, full_name, email, monthly_budget FROM users";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
                ps.setInt(1, 2);
                ps.setString(2, "Ananya");
                ps.setString(3, "ananya@example.com");
                ps.setDouble(4, 8000.00);
                int rows = ps.executeUpdate();
                System.out.println("Inserted rows: " + rows);
            }

            try (PreparedStatement ps = conn.prepareStatement(selectSql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    System.out.println(
                        rs.getInt("user_id") + " | " +
                        rs.getString("full_name") + " | " +
                        rs.getString("email") + " | " +
                        rs.getDouble("monthly_budget")
                    );
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

