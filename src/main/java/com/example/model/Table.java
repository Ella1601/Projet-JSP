package com.example.model;

public class Table {
    private String idtable;
    private String designation;
    private boolean occupation;

    public Table() {}

    public Table(String idtable, String designation, boolean occupation) {
        this.idtable = idtable;
        this.designation = designation;
        this.occupation = occupation;
    }

    public String getIdtable() { return idtable; }

    public void setIdtable(String idtable) { this.idtable = idtable; }

    public String getDesignation() { return designation; }

    public void setDesignation(String designation) { this.designation = designation; }

    public boolean isOccupation() { return occupation; }

    public void setOccupation(boolean occupation) { this.occupation = occupation; }

}
