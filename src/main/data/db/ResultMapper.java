package main.data.db;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Funkcionalni interfejs za mapiranje ResultSet-a na objekat tipa T.
 *
 * @param <T> Tip objekta na koji se mapira ResultSet.
 */
@FunctionalInterface
public interface ResultMapper<T> {
    T map(ResultSet rs) throws SQLException;
}
