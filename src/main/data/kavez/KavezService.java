package main.data.kavez;

import main.data.db.DbService;


import java.sql.PreparedStatement;
import java.util.List;


public class KavezService {
    public static final KavezService INSTANCE = new KavezService();
    private static final String SELECT_KAVEZ = "SELECT * FROM Kavez";
    private static final String INSERT_KAVEZ = "INSERT INTO Kavez (brKav,velKav, zasKav,brHranilica,stanKav,oznOb) values (?, ?, ?, ?, ?, ?);";
    private static final String DELETE_KAVEZ = "DELETE FROM Kavez where brKav=?";
    private static final String UPDATE_KAVEZ = "UPDATE Kavez SET brKav =?,velKav=?, zasKav=?,brHranilica=?,stanKav=?,oznOb=? WHERE brKav=?;";

    public static KavezService getInstance() {
        return INSTANCE;
    }

    public List<Kavez> getAll() {
        return DbService.getInstance().getResults(SELECT_KAVEZ, KavezTransformer::transform);
    }

    public Kavez create(Kavez kavez) {
        return DbService.getInstance().executeUpdate(INSERT_KAVEZ, (PreparedStatement ps) -> KavezTransformer.setParameters(ps, kavez), KavezTransformer::transform);
    }

    public void delete(Long id) {
        DbService.getInstance().executeUpdate(DELETE_KAVEZ, (PreparedStatement ps) -> ps.setLong(1, id), null);
    }

    public void update(main.data.kavez.Kavez kavez) {
        DbService.getInstance().executeUpdate(UPDATE_KAVEZ, (PreparedStatement ps) -> {
            KavezTransformer.setParameters(ps, kavez);
            ps.setLong(10, kavez.getBrKav());
        }, KavezTransformer::transform);
    }
}
