package main.data.radnik;


import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RadnikTransformer {
    private static final String MBR_COLUMN = "mbrUp";
    private static final String JMBG_COLUMN = "jmbg";
    private static final String IME_COLUMN = "imeUp";
    private static final String PREZIME_COLUMN = "prezUp";
    private static final String DAT_ROD_COLUMN = "datRod";
    private static final String GOD_ZAP_COLUMN = "godZap";
    private static final String ZVANJE_COLUMN = "zvanje";
    private static final String POST_BR_COLUMN = "postBr";
    private static final String SIF_RAD_MJ_COLUMN = "sifRadMj";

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
        ps.setDate(7, new java.sql.Date(radnik.getDatRod().getTime()));
        ps.setInt(5, radnik.getGodZap());
        ps.setString(6, radnik.getZvanje());
        ps.setLong(8, radnik.getPostBr());
        ps.setInt(9, radnik.getSifRadMj());
    }
}
