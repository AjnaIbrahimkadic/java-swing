package main.data.oblast;

/**
 * Klasa koja predstavlja oblast sa svim njenim atributima.
 */
public class Oblast {
    private String oznObl;      // Oznaka oblasti
    private String lokObl;      // Lokacija oblasti
    private String stranaSv;    // Strana sveta
    private Double udaljenostObl; // Udaljenost oblasti
    private Double povrObl;     // Površina oblasti

    public Oblast() {
    }

    public Oblast(String oznObl, String lokObl, String stranaSv, Double udaljenostObl, Double povrObl) {
        this.oznObl = oznObl;
        this.lokObl = lokObl;
        this.stranaSv = stranaSv;
        this.udaljenostObl = udaljenostObl;
        this.povrObl = povrObl;
    }

    // Getters
    public String getOznObl() {
        return oznObl;
    }

    // Setters
    public void setOznObl(String oznObl) {
        this.oznObl = oznObl;
    }

    public String getLokObl() {
        return lokObl;
    }

    public void setLokObl(String lokObl) {
        this.lokObl = lokObl;
    }

    public String getStranaSv() {
        return stranaSv;
    }

    public void setStranaSv(String stranaSv) {
        this.stranaSv = stranaSv;
    }

    public Double getUdaljenostObl() {
        return udaljenostObl;
    }

    public void setUdaljenostObl(Double udaljenostObl) {
        this.udaljenostObl = udaljenostObl;
    }

    public Double getPovrObl() {
        return povrObl;
    }

    public void setPovrObl(Double povrObl) {
        this.povrObl = povrObl;
    }

    @Override
    public String toString() {
        return oznObl + " - " + lokObl; // Display format for combo box
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Oblast oblast = (Oblast) obj;
        return oznObl != null ? oznObl.equals(oblast.oznObl) : oblast.oznObl == null;
    }

    @Override
    public int hashCode() {
        return oznObl != null ? oznObl.hashCode() : 0;
    }
}
