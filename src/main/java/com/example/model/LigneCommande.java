package com.example.model;

public class LigneCommande {
    private String idcom;
    private String idplat;
    private int quantite;
    private String nomplat;
    private int pu;

    public LigneCommande () {}

    // Constructeurs, getters, setters
    public LigneCommande(String idcom, String idplat, int quantite) {
        this.idcom = idcom;
        this.idplat = idplat;
        this.quantite = quantite;
    }

    public String getIdcom() {
        return idcom;
    }

    public void setIdcom(String idcom) {
        this.idcom = idcom;
    }

    public String getIdplat() {
        return idplat;
    }

    public void setIdplat(String idplat) {
        this.idplat = idplat;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public String getNomplat() {
        return nomplat;
    }

    public void setNomplat(String nomplat) {
        this.nomplat = nomplat;
    }
    public int getPu() {
        return pu;
    }

    public void setPu(int pu) {
        this.pu = pu;
    }

}
