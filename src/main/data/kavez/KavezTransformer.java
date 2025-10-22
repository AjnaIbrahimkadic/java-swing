package main.data.kavez;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class KavezTransformer {
    private static final String BR_COLUMN = "brKav";
    private static final String VEL_COLUMN = "velKav";
    private static final String ZAS_COLUMN = "zasKav";
    private static final String HRANILICA_COLUMN = "brHranilica";
    private static final String STAN_COLUMN = "stanKav";
    private static final String OZN_COLUMN = "oznObl";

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
