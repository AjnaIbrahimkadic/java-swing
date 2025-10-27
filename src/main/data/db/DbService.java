package main.data.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Servisna klasa za upravljanje bazom podataka.
 * Sadrzi metode za izvrsavanje upita i dobijanje rezultata.
 */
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

    public <T> T executeUpdate(String query, ParameterSetter setter, ResultMapper<T> mapper) {
        // Establish JDBC Connection
        try {
            Connection c = dbConnector.connect();

            // Create a statement
            PreparedStatement st = c.prepareStatement(query);
            setter.setParameters(st);

            // Execute the query
            int count = st.executeUpdate();

            T result = null;

            // Close the connection
            st.close();
            c.close();

            return result;
        } catch (SQLException e) {
            System.err.println("SQL Error: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public <T> List<T> getResults(String query, ParameterSetter setter, ResultMapper<T> mapper) {
        try {
            Connection c = dbConnector.connect();

            // Create a statement
            PreparedStatement st = c.prepareStatement(query);
            setter.setParameters(st);

            // Execute the query
            ResultSet rs = st.executeQuery();

            List<T> list = new ArrayList<>();

            while (rs.next()) {
                list.add(mapper.map(rs));
            }

            // Close the connection
            rs.close();
            st.close();
            c.close();

            return list;
        } catch (SQLException e) {
            System.err.println("SQL Error: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public <T> List<T> getResults(String query, ResultMapper<T> mapper) {
        try {
            Connection c = dbConnector.connect();

            // Create a statement
            PreparedStatement st = c.prepareStatement(query);

            // Execute the query
            ResultSet rs = st.executeQuery();

            List<T> list = new ArrayList<>();

            while (rs.next()) {
                list.add(mapper.map(rs));
            }

            // Close the connection
            rs.close();
            st.close();
            c.close();

            return list;
        } catch (SQLException e) {
            System.err.println("SQL Error: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
