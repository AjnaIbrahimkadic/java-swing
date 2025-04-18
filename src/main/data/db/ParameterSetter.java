package main.data.db;

import java.sql.PreparedStatement;
import java.sql.SQLException;

@FunctionalInterface
public interface ParameterSetter {
    void setParameters(PreparedStatement ps) throws SQLException;
}
