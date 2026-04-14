package cinescope;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/sathwik"; // change if needed
    private static final String USER = "root";    // change to your DB user
    private static final String PASSWORD = "s@thwik23"; // change to your DB password

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
