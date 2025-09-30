package com.example.model;

import java.sql.Date;
import java.sql.Timestamp;

public class Reserver {
    private String idreserv;
    private String idtable;
    private Date dateDeReserv;
    private Timestamp dateReserv;
    private String nomcli;
    private String nomTable;
    private String idcom;

    public Reserver() {}

    public Reserver(String idreserv, String idtable, Date dateDeReserv, Timestamp dateReserv, String nomcli, String idcom) {
        this.idreserv = idreserv;
        this.idtable = idtable;
        this.dateDeReserv = dateDeReserv;
        this.dateReserv = dateReserv;
        this.nomcli = nomcli;
        this.idcom = idcom;
    }

    public Reserver(String idreserv, String idtable, Date dateDeReserv, Timestamp dateReserv, String nomcli) {
        this.idreserv = idreserv;
        this.idtable = idtable;
        this.dateDeReserv = dateDeReserv;
        this.dateReserv = dateReserv;
        this.nomcli = nomcli;
    }

    public String getIdreserv() { return idreserv; }

    public void setIdreserv(String idreserv) { this.idreserv = idreserv; }

    public String getIdtable() { return idtable; }

    public void setIdtable(String idtable) { this.idtable = idtable; }

    public Date getDateDeReserv() { return dateDeReserv; }

    public void setDateDeReserv(Date dateDeReserv) { this.dateDeReserv = dateDeReserv; }

    public Timestamp getDateReserv() {
        return dateReserv;
    }

    public void setDateReserv(Timestamp dateReserv) {
        this.dateReserv = dateReserv;
    }

    public String getNomcli() { return nomcli; }

    public void setNomcli(String nomcli) { this.nomcli = nomcli; }

    public String getNomTable() {
        return nomTable;
    }

    public void setNomTable(String nomTable) {
        this.nomTable = nomTable;
    }

    public String getIdcom() { return idcom; }

    public void  setIdcom(String idcom) { this.idcom = idcom; }

}
