package com.example.dao;

import com.example.model.Menu;
import com.example.utils.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MenuDAO {
    public static List<Menu> getAllMenus() throws Exception {
        List<Menu> menus = new ArrayList<>();

        String sql = "SELECT idplat, nomplat, pu FROM menu";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                menus.add(new Menu(
                        rs.getString("idplat"),
                        rs.getString("nomplat"),
                        rs.getInt("pu")
                ));
            }
        }

        return menus;
    }

    public static void insertMenu(Menu menu) throws Exception {
        String sql = "INSERT INTO menu (idplat, nomplat, pu) VALUES (?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, menu.getIdplat());
            stmt.setString(2, menu.getNomplat());
            stmt.setInt(3, menu.getPu());

            stmt.executeUpdate();
        }
    }

    public static void deleteMenu(String idplat) throws Exception {
        String sql = "DELETE FROM menu WHERE idplat = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, idplat);
            stmt.executeUpdate();
        }
    }

    public static Menu getMenuById(String idplat) throws Exception {
        String sql = "SELECT * FROM menu WHERE idplat = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, idplat);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Menu(
                        rs.getString("idplat"),
                        rs.getString("nomplat"),
                        rs.getInt("pu")
                );
            }
            return null;
        }
    }

    public static void updateMenu(Menu menu) throws Exception {
        String sql = "UPDATE menu SET nomplat = ?, pu = ? WHERE idplat = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, menu.getNomplat());
            stmt.setInt(2, menu.getPu());
            stmt.setString(3, menu.getIdplat());

            stmt.executeUpdate();
        }
    }

    public static List<Menu> findAll() {
        List<Menu> menus = new ArrayList<>();
        try {
            Connection conn = DBUtil.getConnection(); // méthode utilitaire pour obtenir une connexion
            String sql = "SELECT * FROM menu";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Menu m = new Menu();
                m.setIdplat(rs.getString("idplat"));
                m.setNomplat(rs.getString("nomplat"));
                m.setPu(rs.getInt("pu"));
                menus.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return menus;
    }

    public List<Menu> rechercherParNom(String nom) throws Exception {
        List<Menu> resultats = new ArrayList<>();
        Connection conn = DBUtil.getConnection();
        String sql = "SELECT * FROM menu WHERE nomplat ILIKE ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, "%" + nom + "%");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Menu m = new Menu();
            m.setIdplat(rs.getString("idplat"));
            m.setNomplat(rs.getString("nomplat"));
            m.setPu(rs.getInt("pu"));
            resultats.add(m);
        }
        conn.close();
        return resultats;
    }

}
