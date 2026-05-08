package main;

public class Fuvar {

    private String rsz;
    private int idoMasodperc;
    private double osszegEuro;
    private FizetesiMod fizetesiMod;

    public Fuvar(String rsz, int idoMasodperc, double osszegEuro, FizetesiMod fizetesiMod) {
        this.rsz = rsz;
        this.idoMasodperc = idoMasodperc;
        this.osszegEuro = osszegEuro;
        this.fizetesiMod = fizetesiMod;
    }

    public String getRsz() {
        return rsz;
    }

    public int getIdoMasodperc() {
        return idoMasodperc;
    }

    public double getOsszegEuro() {
        return osszegEuro;
    }

    public FizetesiMod getFizetesiMod() {
        return fizetesiMod;
    }

    @Override
    public String toString() {
        return rsz + " " + idoMasodperc + "mp "+ osszegEuro + "€ "+ fizetesiMod;
    }
}