package main.data.kavez;

import main.data.db.DbService;

import java.sql.PreparedStatement;
import java.util.List;

/**
 * Servisna klasa za upravljanje kavezima u bazi podataka.
 * Sadrzi sve potrebne query-e za CRUD operacije.
 */
public class KavezService {
    public static final KavezService INSTANCE = new KavezService();
    private static final String SELECT_KAVEZ = "SELECT * FROM Kavez";
    private static final String INSERT_KAVEZ = "INSERT INTO Kavez (velKav, zasKav,brHranilica,stanKav,oznObl) values (?, ?, ?, ?, ?);";
    private static final String DELETE_KAVEZ = "DELETE FROM Kavez where brKav=?";
    private static final String UPDATE_KAVEZ = "UPDATE Kavez SET velKav=?,zasKav=?,brHranilica=?,stanKav=?,oznObl=? WHERE brKav=?;";

    public static KavezService getInstance() {
        return INSTANCE;
    }

    public List<Kavez> getAll() {
        return DbService.getInstance().getResults(SELECT_KAVEZ, KavezTransformer::transform);
    }

    public Kavez create(Kavez kavez) {
        return DbService.getInstance().executeUpdate(INSERT_KAVEZ, (PreparedStatement ps) -> KavezTransformer.setParameters(ps, kavez), KavezTransformer::transform);
    }

    public void delete(Integer id) {
        DbService.getInstance().executeUpdate(DELETE_KAVEZ, (PreparedStatement ps) -> ps.setInt(1, id), null);
    }

    public void update(main.data.kavez.Kavez kavez) {
        DbService.getInstance().executeUpdate(UPDATE_KAVEZ, (PreparedStatement ps) -> {
            KavezTransformer.setParameters(ps, kavez);
            ps.setInt(6, kavez.getBrKav());
        }, KavezTransformer::transform);
    }
}
