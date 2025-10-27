package main.data.raspored;

import java.sql.ResultSet;
import java.sql.SQLException;

import static main.data.DbColumns.BR_KAV_COLUMN;
import static main.data.DbColumns.IME_ZIV_COLUMN;
import static main.data.DbColumns.NAZIV_VRSTE_COLUMN;
import static main.data.DbColumns.OZN_COLUMN;
import static main.data.DbColumns.STAN_COLUMN;

/**
 * Klasa za transformaciju podataka iz ResultSet-a u ZivotinjaVrstaDetalji objekat.
 */
public class ZivotinjaVrstaDetaljiTransformer {

    public static ZivotinjaVrstaDetalji transform(ResultSet rs) throws SQLException {
        ZivotinjaVrstaDetalji zivotinjaVrstaDetalji = new ZivotinjaVrstaDetalji();
        zivotinjaVrstaDetalji.setImeZivotinje(rs.getString(IME_ZIV_COLUMN));
        zivotinjaVrstaDetalji.setNazivVrste(rs.getString(NAZIV_VRSTE_COLUMN));
        zivotinjaVrstaDetalji.setPorijeklo(rs.getString("porijeklo"));
        zivotinjaVrstaDetalji.setBrojKaveza(rs.getInt(BR_KAV_COLUMN));
        zivotinjaVrstaDetalji.setOznakaOblasti(rs.getString(OZN_COLUMN));
        zivotinjaVrstaDetalji.setStanisteKaveza(rs.getString(STAN_COLUMN));
        return zivotinjaVrstaDetalji;
    }
}
