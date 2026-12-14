import java.sql.Connection;
import java.sql.DriverManager;

public class DbTest {
    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "Rohit";
        String password = "Aniket#4573";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("Connected to Oracle successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
