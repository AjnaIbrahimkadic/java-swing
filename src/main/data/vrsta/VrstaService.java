package main.data.vrsta;

import main.data.db.DbService;

import java.util.List;

/**
 * Servisna klasa za upravljanje vrstama u bazi podataka. Sadrzi sve potrebne query-e za CRUD operacije ili u ovome slucaju samo za citanje.
 */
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
