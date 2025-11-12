package main.data.zivotinja;

import main.data.db.DbService;

import java.sql.PreparedStatement;
import java.util.List;

/**
 * Servisna klasa za upravljanje zivotinjama u bazi podataka. Sadrzi sve potrebne query-e za CRUD operacije.
 */
public class ZivotinjaService {
    public static final ZivotinjaService INSTANCE = new ZivotinjaService();
    private static final String COUNT_ZIVOTINJA = "SELECT COUNT(*) AS broj FROM Zivotinja";
    private static final String SELECT_ZIVOTINJA = "SELECT * FROM Zivotinja";
    private static final String SEARCH_ZIVOTINJA = "SELECT * FROM Zivotinja WHERE lower(imeZiv) LIKE ? OR lower(pol) LIKE ? OR brKart LIKE ?";
    private static final String INSERT_ZIVOTINJA = "INSERT INTO Zivotinja(imeZiv, gRod, gdol, pol, masZiv,brKart,datVak,idVrste,brKav) values (?, ?, ?, ?, ?, ?, ?, ?, ?);";
    private static final String DELETE_ZIVOTINJA = "DELETE FROM Zivotinja where mbrZiv=?";
    private static final String UPDATE_ZIVOTINJA = "UPDATE Zivotinja SET imeZiv=?, gRod=?, gdol=?, pol=?, masZiv=?, brKart=?, datVak=?, idVrste=?, brKav=? WHERE mbrZiv=?;";

    public static ZivotinjaService getInstance() {
        return INSTANCE;
    }

    public List<Zivotinja> getAll() {
        return DbService.getInstance().getResults(SELECT_ZIVOTINJA, ZivotinjaTransformer::transform);
    }

    public Zivotinja create(Zivotinja zivotinja) {
        return DbService.getInstance().executeUpdate(INSERT_ZIVOTINJA, (PreparedStatement ps) -> ZivotinjaTransformer.setParameters(ps, zivotinja), ZivotinjaTransformer::transform);
    }

    public void delete(Long id) {
        DbService.getInstance().executeUpdate(DELETE_ZIVOTINJA, (PreparedStatement ps) -> ps.setLong(1, id), null);
    }

    public void update(Zivotinja zivotinja) {
        DbService.getInstance().executeUpdate(UPDATE_ZIVOTINJA, (PreparedStatement ps) -> {
            ZivotinjaTransformer.setParameters(ps, zivotinja);
            ps.setLong(10, zivotinja.getMbr());
        }, ZivotinjaTransformer::transform);
    }

    public int countZivotinja() {
        List<Integer> results = DbService.getInstance().getResults(COUNT_ZIVOTINJA,
                ps -> {
                },
                rs -> rs.getInt("broj"));
        return results.isEmpty() ? 0 : results.getFirst();
    }

    public List<Zivotinja> search(String searchTerm) {
        String formattedSearch = "%" + searchTerm.toLowerCase() + "%";
        return DbService.getInstance().getResults(SEARCH_ZIVOTINJA, ps -> {
            ps.setString(1, formattedSearch);
            ps.setString(2, formattedSearch);
            ps.setString(3, formattedSearch);
        }, ZivotinjaTransformer::transform);
    }
}
