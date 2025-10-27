package main.data.raspored;

import main.data.db.DbService;

import java.util.List;

/**
 * Servisna klasa za upravljanje rasporedom hranjenja radnika i vrsta u bazi podataka.
 * Sadrzi sve potrebne query-e za CRUD operacije.
 */
public class RasporedService {
    public static final RasporedService INSTANCE = new RasporedService();

    private static final String SELECT_RADNIK_VRSTA_VEZA = """
             select r.mbrUp,
                   r.imeUp,
                   r.prezUp,
                   v.idVrste,
                   v.nazivVrste,
                   h.vrijemeHran,
                   count(z.mbrZiv) as brojZivotinja
                from Radnik r inner join Hrani h on r.mbrUp = h.mbrUp
            inner join Vrsta v on v.idVrste = h.idVrste
            inner join Zivotinja z on z.idVrste = v.idVrste
            group by r.mbrUp, r.imeUp, r.prezUp, v.idVrste, v.nazivVrste, h.vrijemeHran
            order by r.prezUp
            """;

    private static final String SELECT_ZIVOTINJE_U_VRSTI = """
            select z.imeZiv,
               v.nazivVrste,
               v.porijeklo,
               k.brKav,
               k.oznObl,
               k.stanKav
            from Zivotinja z
                inner join Kavez k on z.brKav = k.brKav
                inner join Vrsta v on z.idVrste = v.idVrste
            where z.idVrste = ?
            """;

    private static final String INSERT_RADNIK_VRSTA_VEZA = """
            insert into Hrani(mbrUp, idVrste) values(?, ?) on duplicate key update mbrUp = mbrUp
            """;

    private static final String DELETE_RADNIK_VRSTA_VEZA = """
            delete from Hrani where mbrUp = ? and idVrste = ?
            """;

    public static RasporedService getInstance() {
        return INSTANCE;
    }

    /**
     * Get all possible radnik-kavez combinations with animal counts
     */
    public List<RadnikVrstaAssignment> getAllAssignments() {
        return DbService.getInstance().getResults(SELECT_RADNIK_VRSTA_VEZA, RadnikVrstaTransformer::transform);
    }

    /**
     * Get animals in a specific enclosure
     */
    public List<ZivotinjaVrstaDetalji> getAnimalsDetails(Long idVrste) {
        return DbService.getInstance().getResults(SELECT_ZIVOTINJE_U_VRSTI,
                ps -> ps.setLong(1, idVrste), ZivotinjaVrstaDetaljiTransformer::transform);
    }

    /**
     * Create a new radnik-kavez assignment
     */
    public void createAssignment(Long mbrUp, Long idVrste) {
        DbService.getInstance().executeUpdate(INSERT_RADNIK_VRSTA_VEZA,
                ps -> {
                    ps.setLong(1, mbrUp);
                    ps.setLong(2, idVrste);
                }, null);
    }

    /**
     * Delete a radnik-kavez assignment
     */
    public void deleteAssignment(Long mbrUp, Long idVrste) {
        DbService.getInstance().executeUpdate(DELETE_RADNIK_VRSTA_VEZA,
                ps -> {
                    ps.setLong(1, mbrUp);
                    ps.setLong(2, idVrste);
                }, null);
    }
}

