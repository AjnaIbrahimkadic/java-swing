package main.data.zivotinja;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static main.data.DbColumns.BR_KART_COLUMN;
import static main.data.DbColumns.BR_KAV_COLUMN;
import static main.data.DbColumns.DAT_VAK_COLUMN;
import static main.data.DbColumns.G_DOL_COLUMN;
import static main.data.DbColumns.G_ROD_COLUMN;
import static main.data.DbColumns.ID_VRSTE_COLUMN;
import static main.data.DbColumns.IME_ZIV_COLUMN;
import static main.data.DbColumns.MAS_COLUMN;
import static main.data.DbColumns.MBR_ZIV_COLUMN;
import static main.data.DbColumns.POL_COLUMN;

/**
 * Klasa za transformaciju podataka iz ResultSet-a u Zivotinja objekat i obrnuto.
 */
public class ZivotinjaTransformer {

    public static Zivotinja transform(ResultSet rs) throws SQLException {
        Zivotinja zivotinja = new Zivotinja();
        zivotinja.setMbr(rs.getLong(MBR_ZIV_COLUMN));
        zivotinja.setIme(rs.getString(IME_ZIV_COLUMN));
        zivotinja.setgRod(rs.getInt(G_ROD_COLUMN));
        zivotinja.setgDol(rs.getInt(G_DOL_COLUMN));
        zivotinja.setPol(rs.getString(POL_COLUMN));
        zivotinja.setMasZiv(rs.getFloat(MAS_COLUMN));
        zivotinja.setBrKart(rs.getLong(BR_KART_COLUMN));
        zivotinja.setDatVak(rs.getDate(DAT_VAK_COLUMN));
        zivotinja.setIdVrste(rs.getLong(ID_VRSTE_COLUMN));
        zivotinja.setBrKav(rs.getInt(BR_KAV_COLUMN));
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
