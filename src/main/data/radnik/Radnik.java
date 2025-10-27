package main.data.radnik;

import java.util.Date;

/**
 * Klasa koja predstavlja radnika sa svim njegovim atributima.
 */
public class Radnik {

    private Long mbrUp;
    private Long jmbg;
    private String imeUp;
    private String prezUp;
    private Date datRod;
    private Integer godZap;
    private String zvanje;
    private Long postBr;
    private Integer sifRadMj;

    public Radnik() {
    }

    public Radnik(Long jmbg, String imeUp, String prezUp, Date datRod, Integer godZap, String zvanje, Long postBr, Integer sifRadMj) {

        this.jmbg = jmbg;
        this.imeUp = imeUp;
        this.prezUp = prezUp;
        this.datRod = datRod;
        this.godZap = godZap;
        this.zvanje = zvanje;
        this.postBr = postBr;
        this.sifRadMj = sifRadMj;
    }

    public Long getMbrUp() {
        return mbrUp;
    }

    public void setMbrUp(Long mbrUp) {
        this.mbrUp = mbrUp;
    }

    public Long getJmbg() {
        return jmbg;
    }

    public void setJmbg(Long jmbg) {
        this.jmbg = jmbg;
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

    public Date getDatRod() {
        return datRod;
    }

    public void setDatRod(Date datRod) {
        this.datRod = datRod;
    }

    public Integer getGodZap() {
        return godZap;
    }

    public void setGodZap(Integer godZap) {
        this.godZap = godZap;
    }

    public String getZvanje() {
        return zvanje;
    }

    public void setZvanje(String zvanje) {
        this.zvanje = zvanje;
    }

    public Long getPostBr() {
        return postBr;
    }

    public void setPostBr(Long postBr) {
        this.postBr = postBr;
    }

    public Integer getSifRadMj() {
        return sifRadMj;
    }

    public void setSifRadMj(Integer sifRadMj) {
        this.sifRadMj = sifRadMj;
    }
}

