package main.data.radnik;


import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static main.data.DbColumns.DAT_ROD_COLUMN;
import static main.data.DbColumns.GOD_ZAP_COLUMN;
import static main.data.DbColumns.IME_COLUMN;
import static main.data.DbColumns.JMBG_COLUMN;
import static main.data.DbColumns.MBR_COLUMN;
import static main.data.DbColumns.POST_BR_COLUMN;
import static main.data.DbColumns.PREZIME_COLUMN;
import static main.data.DbColumns.SIF_RAD_MJ_COLUMN;
import static main.data.DbColumns.ZVANJE_COLUMN;

/**
 * Klasa za transformaciju podataka iz ResultSet-a u Radnik objekat.
 */
public class RadnikTransformer {
    public static Radnik transform(ResultSet rs) throws SQLException {
        Radnik radnik = new Radnik();
        radnik.setMbrUp(rs.getLong(MBR_COLUMN));
        radnik.setJmbg(rs.getLong(JMBG_COLUMN));
        radnik.setImeUp(rs.getString(IME_COLUMN));
        radnik.setPrezUp(rs.getString(PREZIME_COLUMN));
        radnik.setDatRod(rs.getDate(DAT_ROD_COLUMN));
        radnik.setGodZap(rs.getInt(GOD_ZAP_COLUMN));
        radnik.setZvanje(rs.getString(ZVANJE_COLUMN));
        radnik.setPostBr(rs.getLong(POST_BR_COLUMN));
        radnik.setSifRadMj(rs.getInt(SIF_RAD_MJ_COLUMN));

        return radnik;

    }

    public static void setParameters(PreparedStatement ps, Radnik radnik) throws SQLException {
        ps.setLong(1, radnik.getJmbg());
        ps.setString(2, radnik.getImeUp());
        ps.setString(3, radnik.getPrezUp());
        ps.setDate(4, new java.sql.Date(radnik.getDatRod().getTime()));
        ps.setInt(5, radnik.getGodZap());
        ps.setString(6, radnik.getZvanje());
        ps.setLong(7, radnik.getPostBr());
        ps.setInt(8, radnik.getSifRadMj());
    }
}
