import java.sql.Connection;
import java.sql.DriverManager;

public class DbTest {
    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "Rohit";
        String password = "YOUR_PASSWORD";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("Connected to Oracle successfully!");
            conn.isValid(2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
