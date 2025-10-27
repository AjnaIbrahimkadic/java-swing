package main.data.vrsta;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Klasa za transformaciju podataka iz ResultSet-a u Vrsta objekat.
 */
public class VrstaTransformer {

    public static Vrsta transform(ResultSet rs) throws SQLException {
        Vrsta vrsta = new Vrsta();
        vrsta.setIdVrste(rs.getLong("idVrste"));
        vrsta.setNazivVrste(rs.getString("nazivVrste"));
        vrsta.setPorijeklo(rs.getString("porijeklo"));
        vrsta.setProsjDob(rs.getInt("prosjDob"));
        vrsta.setProsjMasa(rs.getInt("prosjMasa"));
        vrsta.setVrstaStan(rs.getString("vrstaStan"));
        vrsta.setVrstaHran(rs.getString("vrstaHran"));
        vrsta.setVrijemeRaz(rs.getString("vrijemeRaz"));
        return vrsta;
    }
}
