package com.example.model;

import java.util.Date;
import java.util.List;

public class Commande {
    private String idcom;
    private String nomcli;
    private String typecom;
    private String idtable;
    private Date datecom;
    private String nomTable;
    private boolean etat;

    public Commande(String idcom, String nomcli, String typecom, String idtable, Date datecom) {
        this.idcom = idcom;
        this.nomcli = nomcli;
        this.typecom = typecom;
        this.idtable = idtable;
        this.datecom = datecom;
    }

    public Commande(String idcom, String nomcli, String typecom, String idtable, Date datecom,boolean etat) {
        this.idcom = idcom;
        this.nomcli = nomcli;
        this.typecom = typecom;
        this.idtable = idtable;
        this.datecom = datecom;
        this.etat = etat;
    }

    public Commande() {}

    public String getIdcom() { return idcom; }

    public void setIdcom(String idcom) { this.idcom = idcom; }

    public String getNomcli() { return nomcli; }

    public void setNomcli(String nomcli) {
        this.nomcli = nomcli;
    }

    public String getTypecom() { return typecom; }

    public void setTypecom(String typecom) {
        this.typecom = typecom;
    }

    public String getIdtable() { return idtable; }

    public void setIdtable(String idtable) {
        this.idtable = idtable;
    }

    public Date getDatecom() { return datecom; }

    public void setDatecom(Date datecom) {
        this.datecom = datecom;
    }

    public String getNomTable() { return nomTable; }

    public void setNomTable(String nomTable) {
        this.nomTable = nomTable;
    }

    private List<LigneCommande> lignes; // à gérer dans le formulaire

    public List<LigneCommande> getLignes() {
        return lignes;
    }

    public void setLignes(List<LigneCommande> lignes) {
        this.lignes = lignes;
    }

    public  boolean isEtat() {
        return etat;
    }

    public void setEtat(boolean etat) {
        this.etat = etat;
    }
}

