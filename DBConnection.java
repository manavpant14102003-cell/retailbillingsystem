import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() throws SQLException {

        String url = System.getenv("DB_URL");
        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        return DriverManager.getConnection(url, username, password);
    }

    public static void main(String[] args) {

        try (Connection con = getConnection()) {

            System.out.println("Database Connected Successfully!");

        } catch (SQLException e) {

            System.out.println(e.getMessage());
        }
    }
}