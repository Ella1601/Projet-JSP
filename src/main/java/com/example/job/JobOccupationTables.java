package com.example.job;

import com.example.utils.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class JobOccupationTables {

    public static void verifierEtMettreAJourOccupations() {
        String sql = "UPDATE table1 t " +
                "SET occupation = true " +
                "FROM reserver r " +
                "LEFT JOIN commande c ON r.idcom = c.idcom " +
                "WHERE t.idtable = r.idtable " +
                "AND t.occupation = false " +
                "AND r.date_reserv <= NOW() " +
                "AND NOW() <= r.date_reserv + INTERVAL '2 hour' " + // période de validité
                "AND (c.etat IS NULL OR c.etat = false)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            int updated = ps.executeUpdate();
            System.out.println("Occupation mise à jour sur " + updated + " table(s).");

        } catch (Exception e) {
            System.err.println("Erreur pendant la mise à jour des occupations : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
