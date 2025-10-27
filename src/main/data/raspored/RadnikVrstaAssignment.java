package main.data.raspored;

/**
 * Klasa koja predstavlja dodelu radnika određenoj vrsti životinja zajedno sa brojem životinja koje taj radnik održava.
 */
public class RadnikVrstaAssignment {
    private Long mbrUp;
    private String imeUp;
    private String prezUp;
    private Long vrstaId;
    private String imeVrste;
    private Integer brojZivotinja;

    public RadnikVrstaAssignment() {
    }

    public RadnikVrstaAssignment(Long mbrUp, String imeUp, String prezUp, Long vrstaId, String imeVrste, Integer brojZivotinja) {
        this.mbrUp = mbrUp;
        this.vrstaId = vrstaId;
        this.imeUp = imeUp;
        this.prezUp = prezUp;
        this.imeVrste = imeVrste;
        this.brojZivotinja = brojZivotinja;
    }

    public Long getMbrUp() {
        return mbrUp;
    }

    public void setMbrUp(Long mbrUp) {
        this.mbrUp = mbrUp;
    }

    public String getImeUp() {
        return imeUp;
    }

    public void setImeUp(String imeUp) {
        this.imeUp = imeUp;
    }

    public String getPrezUp() {
        return prezUp;
    }

    public void setPrezUp(String prezUp) {
        this.prezUp = prezUp;
    }

    public Long getVrstaId() {
        return vrstaId;
    }

    public void setVrstaId(Long vrstaId) {
        this.vrstaId = vrstaId;
    }

    public String getImeVrste() {
        return imeVrste;
    }

    public void setImeVrste(String imeVrste) {
        this.imeVrste = imeVrste;
    }

    public Integer getBrojZivotinja() {
        return brojZivotinja;
    }

    public void setBrojZivotinja(Integer brojZivotinja) {
        this.brojZivotinja = brojZivotinja;
    }
}

