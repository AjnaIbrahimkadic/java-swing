package main.data.radnik;
import main.data.db.DbService;



import java.sql.PreparedStatement;
import java.util.List;

public class RadnikService {
    public static final RadnikService INSTANCE = new RadnikService();
    private static final String SELECT_RADNIK = "SELECT * FROM Radnik";
    private static final String INSERT_RADNIK = "INSERT INTO Radnik(mbrUp, jmbg, imeUp, prezUp, datRod, godZap, zvanje, postBr, sifRadMj) values (?, ?, ?, ?, ?, ?, ?, ?, ?);";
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
            ps.setLong(10, radnik.getMbrUp());
        }, RadnikTransformer::transform);
    }

}
