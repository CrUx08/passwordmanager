package database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/crux_db";

    private static final String USER =
        System.getenv("CRUX_DB_USER");

    private static final String PASSWORD =
        System.getenv("CRUX_DB_PASSWORD");

    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Temporary connection test
    public static void main(String[] args) {

        try (Connection connection = getConnection()) {

            System.out.println("CRUX database connected successfully!");

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
    }
}
