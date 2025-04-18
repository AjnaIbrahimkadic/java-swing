package main.data.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DbService {

    public static DbService INSTANCE;
    private DbConnector dbConnector;

    public DbService(DbConnector dbConnector) {
        this.dbConnector = dbConnector;
    }

    public static DbService getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new DbService(new DbConnector());
        }

        return INSTANCE;
    }

    public int executeUpdate(String query) {
        // Establish JDBC Connection
        try {
            Connection c = dbConnector.connect();

            // Create a statement
            Statement st = c.createStatement();

            // Execute the query
            int count = st.executeUpdate(query);

            // Close the connection
            st.close();
            c.close();

            return count;
        } catch (SQLException e) {
            System.err.println("SQL Error: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public ResultSet executeSelect(String query) {
        // Establish JDBC Connection
        try {
            Connection c = dbConnector.connect();

            // Create a statement
            PreparedStatement st = c.prepareStatement(query);

            // Execute the query
            ResultSet rs = st.executeQuery();

            // Close the connection
            st.close();
            c.close();

            return rs;
        } catch (SQLException e) {
            System.err.println("SQL Error: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public <T> List<T> getResults(String query, ResultMapper<T> mapper) {
        try {
            ResultSet rs = executeSelect(query);

            List<T> list = new ArrayList<>();

            while (rs.next()) {
                list.add(mapper.map(rs));
            }

            return list;
        } catch (SQLException e) {
            System.err.println("SQL Error: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
