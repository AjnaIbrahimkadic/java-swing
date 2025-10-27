package main.data.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Klasa za uspostavljanje konekcije sa bazom podataka.
 */
public class DbConnector {
    private static final String CONNECTION_URL = "jdbc:mysql://localhost:3306/Zooloski_vrt";
    private static final String USERNAME = "user";
    private static final String PASSWORD = "pass";

    public Connection connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Establish connection
            return DriverManager.getConnection(CONNECTION_URL, USERNAME, PASSWORD);
        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
