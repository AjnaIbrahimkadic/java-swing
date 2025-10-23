package main.data.vrsta;

import main.data.db.DbService;

import java.util.List;

public class VrstaService {
    private static final String SELECT_VRSTA = "SELECT * FROM Vrsta";
    private static VrstaService instance = new VrstaService();

    private VrstaService() {
    }

    public static VrstaService getInstance() {
        return instance;
    }

    public List<Vrsta> getAll() {
        return DbService.getInstance().getResults(SELECT_VRSTA, VrstaTransformer::transform);
    }
}
