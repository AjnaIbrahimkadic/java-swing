package main.data.RadMjesto;

import main.data.db.DbService;
import main.data.RadMjesto.RadMjesto;
import main.data.RadMjesto.RadMjestoTransformer;

import java.util.List;

/**
 * Servisna klasa za upravljanje radMjestoma u bazi podataka. Sadrzi sve potrebne query-e za CRUD operacije ili u ovome slucaju samo za citanje.
 */
public class RadMjestoService {
    private static final String SELECT_RADMJESTO = "SELECT * FROM RadMjesto";
    private static main.data.RadMjesto.RadMjestoService instance = new main.data.RadMjesto.RadMjestoService();

    private RadMjestoService() {
    }

    public static main.data.RadMjesto.RadMjestoService getInstance() {
        return instance;
    }

    public static List<RadMjesto> getAll() {
        return DbService.getInstance().getResults(SELECT_RADMJESTO, RadMjestoTransformer::transform);
    }
}
