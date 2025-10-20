package main.data.zivotinja;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ZivotinjaTransformer {

    private static final String MBR_COLUMN = "mbrZiv";
    private static final String IME_COLUMN = "imeZiv";
    private static final String G_ROD_COLUMN = "gRod";
    private static final String G_DOL_COLUMN = "gDol";
    private static final String POL_COLUMN = "pol";
    private static final String MAS_COLUMN = "masZiv";
    private static final String BR_KART_COLUMN = "brKart";
    private static final String DAT_VAK_COLUMN = "datVak";
    private static final String ID_VRSTE_COLUMN = "idVrste";
    private static final String BR_KAV_COLUMN = "brKav";

    public static Zivotinja transform(ResultSet rs) throws SQLException {
        Zivotinja zivotinja = new Zivotinja();
        zivotinja.setMbr(rs.getLong(MBR_COLUMN));
        zivotinja.setIme(rs.getString(IME_COLUMN));
        zivotinja.setgRod(rs.getInt(G_ROD_COLUMN));
        zivotinja.setgDol(rs.getInt(G_DOL_COLUMN));
        zivotinja.setPol(rs.getString(POL_COLUMN));
        zivotinja.setMasZiv(rs.getFloat(MAS_COLUMN));
        zivotinja.setBrKart(rs.getLong(BR_KART_COLUMN));
        zivotinja.setDatVak(rs.getDate(DAT_VAK_COLUMN));
        zivotinja.setIdVrste(rs.getLong(ID_VRSTE_COLUMN));
        zivotinja.setBrKav(rs.getLong(BR_KAV_COLUMN));
        return zivotinja;
    }

    public static void setParameters(PreparedStatement ps, Zivotinja zivotinja) throws SQLException {
        ps.setString(1, zivotinja.getIme());
        ps.setInt(2, zivotinja.getgRod());
        ps.setInt(3, zivotinja.getgDol());
        ps.setString(4, zivotinja.getPol());
        ps.setFloat(5, zivotinja.getMasZiv());
        ps.setLong(6, zivotinja.getBrKart());
        ps.setDate(7, new java.sql.Date(zivotinja.getDatVak().getTime()));
        ps.setLong(8, zivotinja.getIdVrste());
        ps.setLong(9, zivotinja.getBrKav());
    }
}
