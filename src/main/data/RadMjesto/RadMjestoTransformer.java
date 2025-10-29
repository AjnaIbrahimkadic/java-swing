package main.data.RadMjesto;

import main.data.vrsta.Vrsta;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Klasa za transformaciju podataka iz ResultSet-a u Vrsta objekat.
 */
public class RadMjestoTransformer {
    public static RadMjesto transform(ResultSet rs) throws SQLException {
        RadMjesto RadMjesto = new RadMjesto();
        RadMjesto.setSifRadMj(rs.getInt("SifRadMj"));
        RadMjesto.setNazivRadMj(rs.getString("NazivRadMj"));
        RadMjesto.setZanimanje(rs.getString("Zanimanje"));
        RadMjesto.setBrojIzv(rs.getInt("BrojIzv"));

        return RadMjesto;
    }
}


