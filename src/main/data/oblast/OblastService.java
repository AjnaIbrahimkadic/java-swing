package main.data.oblast;

import main.data.db.DbService;

import java.util.List;

/**
 * Servisna klasa za upravljanje oblastima u bazi podataka.
 * Sadrzi sve potrebne query-e za CRUD operacije.
 */
public class OblastService {
    private static final String SELECT_OBLAST = "SELECT * FROM Oblast";
    private static OblastService instance = new OblastService();

    private OblastService() {
    }

    public static OblastService getInstance() {
        return instance;
    }

    public List<Oblast> getAll() {
        return DbService.getInstance().getResults(SELECT_OBLAST, OblastTransformer::transform);
    }
}
