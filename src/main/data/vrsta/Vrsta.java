package main.data.vrsta;

/**
 * Klasa koja predstavlja entitet Vrsta u sistemu.
 */
public class Vrsta {
    private Long idVrste;        // ID vrste
    private String nazivVrste;   // Naziv vrste
    private String porijeklo;    // Porijeklo
    private Integer prosjDob;    // Prosječna dob
    private Integer prosjMasa;   // Prosječna masa
    private String vrstaStan;    // Vrsta staništa
    private String vrstaHran;    // Vrsta hranjena
    private String vrijemeRaz;   // Vrijeme razmnožavanja

    public Vrsta() {
    }

    public Vrsta(Long idVrste, String nazivVrste, String porijeklo, Integer prosjDob,
                 Integer prosjMasa, String vrstaStan, String vrstaHran, String vrijemeRaz) {
        this.idVrste = idVrste;
        this.nazivVrste = nazivVrste;
        this.porijeklo = porijeklo;
        this.prosjDob = prosjDob;
        this.prosjMasa = prosjMasa;
        this.vrstaStan = vrstaStan;
        this.vrstaHran = vrstaHran;
        this.vrijemeRaz = vrijemeRaz;
    }

    // Getters
    public Long getIdVrste() {
        return idVrste;
    }

    // Setters
    public void setIdVrste(Long idVrste) {
        this.idVrste = idVrste;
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

    public Integer getProsjDob() {
        return prosjDob;
    }

    public void setProsjDob(Integer prosjDob) {
        this.prosjDob = prosjDob;
    }

    public Integer getProsjMasa() {
        return prosjMasa;
    }

    public void setProsjMasa(Integer prosjMasa) {
        this.prosjMasa = prosjMasa;
    }

    public String getVrstaStan() {
        return vrstaStan;
    }

    public void setVrstaStan(String vrstaStan) {
        this.vrstaStan = vrstaStan;
    }

    public String getVrstaHran() {
        return vrstaHran;
    }

    public void setVrstaHran(String vrstaHran) {
        this.vrstaHran = vrstaHran;
    }

    public String getVrijemeRaz() {
        return vrijemeRaz;
    }

    public void setVrijemeRaz(String vrijemeRaz) {
        this.vrijemeRaz = vrijemeRaz;
    }

    @Override
    public String toString() {
        return idVrste + " - " + nazivVrste; // Display format for combo box
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vrsta vrsta = (Vrsta) obj;
        return idVrste != null ? idVrste.equals(vrsta.idVrste) : vrsta.idVrste == null;
    }

    @Override
    public int hashCode() {
        return idVrste != null ? idVrste.hashCode() : 0;
    }
}
