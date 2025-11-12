package main.data.radnik;

import main.data.db.DbService;

import java.sql.PreparedStatement;
import java.util.List;

/**
 * Servisna klasa za upravljanje radnicima u bazi podataka.
 * Sadrzi sve potrebne query-e za CRUD operacije.
 */
public class RadnikService {
    public static final RadnikService INSTANCE = new RadnikService();
    private static final String SELECT_RADNIK = "SELECT * FROM Radnik";
    private static final String SEARCH_RADNIK = "SELECT * FROM Radnik WHERE lower(imeUp) LIKE ? OR lower(prezUp) LIKE ? OR jmbg LIKE ?";
    private static final String INSERT_RADNIK = "INSERT INTO Radnik( jmbg, imeUp, prezUp, datRod, godZap, zvanje, postBr, sifRadMj) values ( ?, ?, ?, ?, ?, ?, ?, ?);";
    private static final String DELETE_RADNIK = "DELETE FROM Radnik where mbrUp=?";
    private static final String UPDATE_RADNIK = "UPDATE Radnik SET jmbg=?, imeUp=?, prezUp=?, datRod=?, godZap=?, zvanje=?, postBr=?, sifRadMj=? WHERE mbrUp=?;";

    public static RadnikService getInstance() {
        return INSTANCE;
    }

    public List<Radnik> getAll() {
        return DbService.getInstance().getResults(SELECT_RADNIK, RadnikTransformer::transform);
    }

    public Radnik create(Radnik radnik) {
        return DbService.getInstance().executeUpdate(INSERT_RADNIK, (PreparedStatement ps) -> RadnikTransformer.setParameters(ps, radnik), RadnikTransformer::transform);
    }

    public void delete(Long id) {
        DbService.getInstance().executeUpdate(DELETE_RADNIK, (PreparedStatement ps) -> ps.setLong(1, id), null);
    }

    public void update(Radnik radnik) {
        DbService.getInstance().executeUpdate(UPDATE_RADNIK, (PreparedStatement ps) -> {
            RadnikTransformer.setParameters(ps, radnik);
            ps.setLong(9, radnik.getMbrUp());
        }, RadnikTransformer::transform);
    }

    public List<Radnik> search(String searchTerm) {
        String formattedSearch = "%" + searchTerm.toLowerCase() + "%";
        return DbService.getInstance().getResults(SEARCH_RADNIK, ps -> {
            ps.setString(1, formattedSearch);
            ps.setString(2, formattedSearch);
            ps.setString(3, formattedSearch);
        }, RadnikTransformer::transform);
    }
}
