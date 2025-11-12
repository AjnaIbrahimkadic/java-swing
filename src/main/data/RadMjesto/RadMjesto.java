package main.data.RadMjesto;

public class RadMjesto {
    private Integer sifRadMj; //šifra radnog mjesta
    private String nazivRadMj; //naziv radnog mjesta
    private String zanimanje;  // zanimanje potrebno za navedeno radno mjesto
    private Integer brojIzv;  //broj izvršilaca za dato radno mjesto


    public RadMjesto() {

    }

    public RadMjesto(Integer sifRadMj, String nazivRadMj, String zanimanje, Integer brojIzv) {
        this.sifRadMj = sifRadMj;
        this.nazivRadMj = nazivRadMj;
        this.zanimanje = zanimanje;
        this.brojIzv = brojIzv;
    }

    public Integer getSifRadMj() {
        return sifRadMj;
    }

    public void setSifRadMj(Integer sifRadMj) {
        this.sifRadMj = sifRadMj;
    }

    public String getNazivRadMj() {
        return nazivRadMj;
    }

    public void setNazivRadMj(String nazivRadMj) {
        this.nazivRadMj = nazivRadMj;
    }

    public String getZanimanje() {
        return zanimanje;
    }

    public void setZanimanje(String zanimanje) {
        this.zanimanje = zanimanje;
    }

    public Integer getbrojIzv() {
        return brojIzv;
    }

    public void setBrojIzv(Integer brojIzv) {
        this.brojIzv = brojIzv;
    }

    @Override
    public String toString() {
        return sifRadMj + " - " + nazivRadMj; // Display format for combo box
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        RadMjesto RadMjesto = (RadMjesto) obj;
        return sifRadMj != null ? sifRadMj.equals(RadMjesto.sifRadMj) : RadMjesto.sifRadMj == null;
    }

    @Override
    public int hashCode() {
        return sifRadMj != null ? sifRadMj.hashCode() : 0;
    }


}