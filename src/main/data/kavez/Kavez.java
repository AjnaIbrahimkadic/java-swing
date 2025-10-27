package main.data.kavez;

/**
 * Klasa koja predstavlja kavez sa svim njegovim atributima.
 */
public class Kavez {
    private Integer brKav;
    private Long velKav;
    private String zasKav;
    private Integer brHranilica;
    private String stanKav;
    private String oznObl;

    public Kavez() {
    }

    public Kavez(Long velKav, String zasKav, Integer brHranilica, String stanKav, String oznObl) {
        this.velKav = velKav;
        this.zasKav = zasKav;
        this.brHranilica = brHranilica;
        this.stanKav = stanKav;
        this.oznObl = oznObl;
    }

    public Kavez(Integer brKav, Long velKav, String zasKav, Integer brHranilica, String stanKav, String oznObl) {
        this.brKav = brKav;
        this.velKav = velKav;
        this.zasKav = zasKav;
        this.brHranilica = brHranilica;
        this.stanKav = stanKav;
        this.oznObl = oznObl;
    }

    public Integer getBrKav() {
        return brKav;
    }

    public void setBrKav(Integer brKav) {
        this.brKav = brKav;
    }

    public Long getVelKav() {
        return velKav;
    }

    public void setVelKav(Long velKav) {
        this.velKav = velKav;
    }

    public String getZasKav() {
        return zasKav;
    }

    public void setZasKav(String zasKav) {
        this.zasKav = zasKav;
    }

    public Integer getBrHranilica() {
        return brHranilica;
    }

    public void setBrHranilica(Integer brHranilica) {
        this.brHranilica = brHranilica;
    }

    public String getStanKav() {
        return stanKav;
    }

    public void setStanKav(String stanKav) {
        this.stanKav = stanKav;
    }

    public String getOznObl() {
        return oznObl;
    }

    public void setOznObl(String oznObl) {
        this.oznObl = oznObl;
    }

    @Override
    public String toString() {
        return oznObl + " - " + zasKav + " - " + stanKav + " (" + velKav + " m²)";
    }
}
