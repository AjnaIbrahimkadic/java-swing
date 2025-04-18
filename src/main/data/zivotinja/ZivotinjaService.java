package main.data.zivotinja;

import main.data.db.DbService;

import java.util.List;

public class ZivotinjaService {
    private static final String SELECT_ZIVOTINJA = "SELECT * FROM zivotinja";

    public static ZivotinjaService INSTANCE = new ZivotinjaService();

    public static ZivotinjaService getInstance() {
        return INSTANCE;
    }

    public List<Zivotinja> getAll() {
        return DbService.getInstance().getResults(SELECT_ZIVOTINJA, ZivotinjaTransformer::transform);
    }
}
