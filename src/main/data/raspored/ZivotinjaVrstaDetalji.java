package main.data.raspored;

/**
 * Klasa koja predstavlja detalje o zivotinji i njenoj vrsti u kontekstu rasporeda.
 */
public class ZivotinjaVrstaDetalji {
    private String imeZivotinje;
    private String nazivVrste;
    private String porijeklo;
    private Integer brojKaveza;
    private String oznakaOblasti;
    private String stanisteKaveza;

    public ZivotinjaVrstaDetalji() {
    }

    public String getImeZivotinje() {
        return imeZivotinje;
    }

    public void setImeZivotinje(String imeZivotinje) {
        this.imeZivotinje = imeZivotinje;
    }

    public String getNazivVrste() {
        return nazivVrste;
    }

    public void setNazivVrste(String nazivVrste) {
        this.nazivVrste = nazivVrste;
    }

    public String getPorijeklo() {
        return porijeklo;
    }

    public void setPorijeklo(String porijeklo) {
        this.porijeklo = porijeklo;
    }

    public Integer getBrojKaveza() {
        return brojKaveza;
    }

    public void setBrojKaveza(Integer brojKaveza) {
        this.brojKaveza = brojKaveza;
    }

    public String getOznakaOblasti() {
        return oznakaOblasti;
    }

    public void setOznakaOblasti(String oznakaOblasti) {
        this.oznakaOblasti = oznakaOblasti;
    }

    public String getStanisteKaveza() {
        return stanisteKaveza;
    }

    public void setStanisteKaveza(String stanisteKaveza) {
        this.stanisteKaveza = stanisteKaveza;
    }

    @Override
    public String toString() {
        return imeZivotinje + " (" + nazivVrste + "), Kavez: " + brojKaveza + " - " + oznakaOblasti + " [" + stanisteKaveza + "]";
    }
}
