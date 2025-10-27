package main.data.db;

import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Funkcionalni interfejs za postavljanje parametara u PreparedStatement.
 */
@FunctionalInterface
public interface ParameterSetter {
    void setParameters(PreparedStatement ps) throws SQLException;
}
