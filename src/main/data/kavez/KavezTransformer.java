package main.data.kavez;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static main.data.DbColumns.BR_COLUMN;
import static main.data.DbColumns.HRANILICA_COLUMN;
import static main.data.DbColumns.OZN_COLUMN;
import static main.data.DbColumns.STAN_COLUMN;
import static main.data.DbColumns.VEL_COLUMN;
import static main.data.DbColumns.ZAS_COLUMN;

/**
 * Klasa za transformaciju podataka iz ResultSet-a u Kavez objekat.
 */
public class KavezTransformer {
    public static Kavez transform(ResultSet rs) throws SQLException {
        Kavez kavez = new Kavez();
        kavez.setBrKav(rs.getInt(BR_COLUMN));
        kavez.setVelKav(rs.getLong(VEL_COLUMN));
        kavez.setZasKav(rs.getString(ZAS_COLUMN));
        kavez.setBrHranilica(rs.getInt(HRANILICA_COLUMN));
        kavez.setStanKav(rs.getString(STAN_COLUMN));
        kavez.setOznObl(rs.getString(OZN_COLUMN));

        return kavez;
    }

    public static void setParameters(PreparedStatement ps, Kavez kavez) throws SQLException {
        ps.setLong(1, kavez.getVelKav());
        ps.setString(2, kavez.getZasKav());
        ps.setInt(3, kavez.getBrHranilica());
        ps.setString(4, kavez.getStanKav());
        ps.setString(5, kavez.getOznObl());
    }
}
