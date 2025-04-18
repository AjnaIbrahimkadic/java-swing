package main.data.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnector {
    private static final String CONNECTION_URL = "jdbc:mysql://localhost:3306/zooloski_vrt";
    private static final String USERNAME = "zookeeper";
    private static final String PASSWORD = "password";

    public Connection connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Establish connection
            return DriverManager.getConnection(CONNECTION_URL, USERNAME, PASSWORD);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
