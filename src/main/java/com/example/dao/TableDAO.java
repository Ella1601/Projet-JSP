package com.example.dao;

import com.example.model.Table;
import com.example.utils.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class TableDAO {

    // Lire toutes les tables
    public static List<Table> getAllTables() throws Exception {
        List<Table> tables = new ArrayList<>();

        String sql = "SELECT idtable, designation, occupation FROM table1"; // ⚠ si "table" pose problème, renomme en "tables"

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                tables.add(new Table(
                        rs.getString("idtable"),
                        rs.getString("designation"),
                        rs.getBoolean("occupation")
                ));
            }
        }

        return tables;
    }

    // Ajouter une table
    public static void insertTable(Table table) throws Exception {
        String sql = "INSERT INTO table1 (idtable, designation, occupation) VALUES (?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, table.getIdtable());
            stmt.setString(2, table.getDesignation());
            stmt.setBoolean(3, table.isOccupation());

            stmt.executeUpdate();
        }
    }

    // Supprimer une table
    public static void deleteTable(String idtable) throws Exception {
        String sql = "DELETE FROM table1 WHERE idtable = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, idtable);
            stmt.executeUpdate();
        }
    }

    // Lire une table par ID
    public static Table getTableById(String idtable) throws Exception {
        String sql = "SELECT * FROM table1 WHERE idtable = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, idtable);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Table(
                        rs.getString("idtable"),
                        rs.getString("designation"),
                        rs.getBoolean("occupation")
                );
            }
            return null;
        }
    }

    // Modifier une table
    public static void updateTable(Table table) throws Exception {
        String sql = "UPDATE table1 SET designation = ?, occupation = ? WHERE idtable = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, table.getDesignation());
            stmt.setBoolean(2, table.isOccupation());
            stmt.setString(3, table.getIdtable());

            stmt.executeUpdate();
        }
    }

    public static List<Table> getTablesLibres() {
        List<Table> libres = new ArrayList<>();
        String sql = "SELECT * FROM table1 WHERE occupation = false"; // ou 0 si occupation est un int

        try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
        ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Table t = new Table();
                t.setIdtable(rs.getString("idtable"));
                t.setDesignation(rs.getString("designation"));
                t.setOccupation(rs.getBoolean("occupation"));
                libres.add(t);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return libres;
    }

    public static void rendreLibre(String idtable) throws Exception {
        Connection conn = null;
        PreparedStatement stmt = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE table1 SET occupation = false WHERE idtable = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, idtable);
            stmt.executeUpdate();
        } finally {
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        }
    }


}
