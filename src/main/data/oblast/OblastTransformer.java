package main.data.oblast;

import java.sql.ResultSet;
import java.sql.SQLException;

public class OblastTransformer {

    public static Oblast transform(ResultSet rs) throws SQLException {
        Oblast oblast = new Oblast();
        oblast.setOznObl(rs.getString("oznObl"));
        oblast.setLokObl(rs.getString("lokObl"));
        oblast.setStranaSv(rs.getString("stranaSv"));
        oblast.setUdaljenostObl(rs.getDouble("udaljenostObl"));
        oblast.setPovrObl(rs.getDouble("povrObl"));
        return oblast;
    }
}
