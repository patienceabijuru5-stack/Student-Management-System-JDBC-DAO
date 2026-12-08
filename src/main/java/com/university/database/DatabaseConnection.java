
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// PostgreSQL database details
private static final String URL =
        "jdbc:postgresql://localhost:5432/university_db";

private static final String USER = "postgres";

// Your PostgreSQL password
private static final String PASSWORD =
        System.getenv("DB_PASSWORD");

// Establish database connection
public static Connection getConnection() throws SQLException {

    if (PASSWORD == null || PASSWORD.isBlank()) {
        throw new SQLException(
                "Database password is missing. Set DB_PASSWORD in IntelliJ."
        );
    }

    return DriverManager.getConnection(URL, USER, PASSWORD);
}

// Test database connection
void main() {

    try (Connection connection = getConnection()) {

        IO.println("================================");
        IO.println("DATABASE CONNECTION SUCCESSFUL!");
        IO.println("================================");

        IO.println(
                "Database Name: " + connection.getCatalog()
        );

        IO.println(
                "Connection Status: Connected"
        );

    } catch (SQLException e) {

        IO.println("DATABASE CONNECTION FAILED!");
        IO.println("Error: " + e.getMessage());

        e.printStackTrace();
    }
}
