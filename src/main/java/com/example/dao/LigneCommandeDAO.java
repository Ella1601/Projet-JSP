package com.example.dao;

import com.example.model.LigneCommande;
import com.example.utils.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class LigneCommandeDAO {
    public static List<LigneCommande> findByCommandeId(String idcom) throws Exception {
        List<LigneCommande> lignes = new ArrayList<>();

        String sql = "SELECT lc.*, m.pu, m.nomplat " +
                "FROM ligne_commande lc " +
                "JOIN menu m ON lc.idplat = m.idplat " +
                "WHERE lc.idcom = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, idcom);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    LigneCommande ligne = new LigneCommande(
                            rs.getString("idcom"),
                            rs.getString("idplat"),
                            rs.getInt("quantite")
                    );
                    ligne.setNomplat(rs.getString("nomplat")); // ici on ajoute le nom du plat
                    ligne.setPu(rs.getInt("pu"));
                    lignes.add(ligne);
                }
            }
        }
        return lignes;
    }

    public static void deleteByCommandeId(String idcom) throws Exception {
        String sql = "DELETE FROM ligne_commande WHERE idcom = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, idcom);
            stmt.executeUpdate();
        }
    }

    public static void insertLigneCommande(LigneCommande ligne) throws Exception {
        String sql = "INSERT INTO ligne_commande (idcom, idplat, quantite) VALUES (?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, ligne.getIdcom());
            stmt.setString(2, ligne.getIdplat());
            stmt.setInt(3, ligne.getQuantite());
            stmt.executeUpdate();
        }
    }

}

