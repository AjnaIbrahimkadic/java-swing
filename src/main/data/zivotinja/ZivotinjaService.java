package main.data.zivotinja;

import main.data.db.DbService;

import java.sql.PreparedStatement;
import java.util.List;

public class ZivotinjaService {
    private static final String SELECT_ZIVOTINJA = "SELECT * FROM Zivotinja";
    private static final String INSERT_ZIVOTINJA = "INSERT INTO Zivotinja(imeZiv, gRod, gdol, pol, masZiv,brKart,datVak,idVrste,brKav) values (?, ?, ?, ?, ?, ?, ?, ?, ?);";
    private static final String DELETE_ZIVOTINJA = "DELETE FROM Zivotinja where id=?";
    private static final String UPDATE_ZIVOTINJA = "UPDATE Zivotinja SET ";
    public static ZivotinjaService INSTANCE = new ZivotinjaService();

    public static ZivotinjaService getInstance() {
        return INSTANCE;
    }

    public List<Zivotinja> getAll() {
        return DbService.getInstance().getResults(SELECT_ZIVOTINJA, ZivotinjaTransformer::transform);
    }

    public Zivotinja create(Zivotinja zivotinja) {
        return DbService.getInstance().executeUpdate(INSERT_ZIVOTINJA, (PreparedStatement ps) -> ZivotinjaTransformer.setParameters(ps, zivotinja), ZivotinjaTransformer::transform);
    }
}
