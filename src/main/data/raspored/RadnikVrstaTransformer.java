package main.data.raspored;

import java.sql.ResultSet;
import java.sql.SQLException;

import static main.data.DbColumns.BROJ_ZIVOTINJA_COLUMN;
import static main.data.DbColumns.ID_VRSTE_COLUMN;
import static main.data.DbColumns.IME_COLUMN;
import static main.data.DbColumns.MBR_COLUMN;
import static main.data.DbColumns.NAZIV_VRSTE_COLUMN;
import static main.data.DbColumns.PREZIME_COLUMN;

/**
 * Klasa za transformaciju podataka iz ResultSet-a u RadnikVrstaAssignment objekat.
 */
public class RadnikVrstaTransformer {

    public static RadnikVrstaAssignment transform(ResultSet rs) throws SQLException {
        RadnikVrstaAssignment radnikVrstaAssignment = new RadnikVrstaAssignment();
        radnikVrstaAssignment.setMbrUp(rs.getLong(MBR_COLUMN));
        radnikVrstaAssignment.setImeUp(rs.getString(IME_COLUMN));
        radnikVrstaAssignment.setPrezUp(rs.getString(PREZIME_COLUMN));
        radnikVrstaAssignment.setVrstaId(rs.getLong(ID_VRSTE_COLUMN));
        radnikVrstaAssignment.setImeVrste(rs.getString(NAZIV_VRSTE_COLUMN));
        radnikVrstaAssignment.setBrojZivotinja(rs.getInt(BROJ_ZIVOTINJA_COLUMN));
        return radnikVrstaAssignment;
    }
}
