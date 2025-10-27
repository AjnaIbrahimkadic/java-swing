package main.data.zivotinja;


import java.util.Date;

/**
 * Klasa koja predstavlja entitet Zivotinja u sistemu.
 */
public class Zivotinja {
    private Long mbr;
    private String ime;
    private Integer gRod;
    private Integer gDol;
    private String pol;
    private Float masZiv;
    private Long brKart;
    private Date datVak;
    private Long idVrste;
    private Integer brKav;

    public Zivotinja() {
    }

    public Zivotinja(String ime, Integer gRod, Integer gDol, String pol, Float masZiv, Long brKart, Date datVak, Long idVrste, Integer brKav) {
        this.ime = ime;
        this.gRod = gRod;
        this.gDol = gDol;
        this.pol = pol;
        this.masZiv = masZiv;
        this.brKart = brKart;
        this.datVak = datVak;
        this.idVrste = idVrste;
        this.brKav = brKav;
    }

    public Long getMbr() {
        return mbr;
    }

    public void setMbr(Long mbr) {
        this.mbr = mbr;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public Integer getgRod() {
        return gRod;
    }

    public void setgRod(Integer gRod) {
        this.gRod = gRod;
    }

    public Integer getgDol() {
        return gDol;
    }

    public void setgDol(Integer gDol) {
        this.gDol = gDol;
    }

    public String getPol() {
        return pol;
    }

    public void setPol(String pol) {
        this.pol = pol;
    }

    public Float getMasZiv() {
        return masZiv;
    }

    public void setMasZiv(Float masZiv) {
        this.masZiv = masZiv;
    }

    public Long getBrKart() {
        return brKart;
    }

    public void setBrKart(Long brKart) {
        this.brKart = brKart;
    }

    public Date getDatVak() {
        return datVak;
    }

    public void setDatVak(Date datVak) {
        this.datVak = datVak;
    }

    public Long getIdVrste() {
        return idVrste;
    }

    public void setIdVrste(Long idVrste) {
        this.idVrste = idVrste;
    }

    public Integer getBrKav() {
        return brKav;
    }

    public void setBrKav(Integer brKav) {
        this.brKav = brKav;
    }
}
