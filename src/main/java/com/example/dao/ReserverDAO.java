package com.example.dao;

import com.example.model.Reserver;
import com.example.utils.DBUtil;

import java.sql.*;
import java.sql.Date;
import java.util.*;

import static com.example.dao.CommandeDAO.getNomTable;

public class ReserverDAO {
    public static List<Reserver> getAllReservations() throws Exception {
        List<Reserver> reservers = new ArrayList<>();
        String sql = "SELECT r.*, t.designation AS nomTable " +
                "FROM reserver r " +
                "LEFT JOIN table1 t ON r.idtable = t.idtable"; // Assure-toi que le nom est correct

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Reserver r = new Reserver(
                        rs.getString("idreserv"),
                        rs.getString("idtable"),
                        rs.getDate("date_de_reserv"),
                        rs.getTimestamp("date_reserv"),
                        rs.getString("nomcli"),
                        rs.getString("idcom")
                );
                r.setNomTable(rs.getString("nomTable")); // Ajout du nom de la table
                reservers.add(r);
            }
        }
        return reservers;
    }

    public static List<Reserver> getReservationsFiltrees(String nomcli, Timestamp dateUnique, Timestamp dateDebut, Timestamp dateFin) {
        List<Reserver> liste = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM reserver WHERE 1=1");

        boolean hasNomCli = nomcli != null && !nomcli.trim().isEmpty();
        boolean hasDateUnique = dateUnique != null;
        boolean hasDateRange = dateDebut != null && dateFin != null;

        if (hasNomCli) {
            sql.append(" AND LOWER(nomcli) LIKE LOWER(?)");
        }
        if (hasDateUnique) {
            sql.append(" AND DATE(date_reserv) = ?");
        } else if (hasDateRange) {
            sql.append(" AND DATE(date_reserv) BETWEEN ? AND ?");
        }

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            int index = 1;
            if (hasNomCli) {
                stmt.setString(index++, "%" + nomcli.trim() + "%");
            }
            if (hasDateUnique) {
                stmt.setTimestamp(index++, dateUnique);
            } else if (hasDateRange) {
                stmt.setTimestamp(index++, dateDebut);
                stmt.setTimestamp(index++, dateFin);
            }

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Reserver r = new Reserver();
                r.setIdreserv(rs.getString("idreserv"));
                r.setIdtable(rs.getString("idtable"));
                r.setIdcom(rs.getString("idcom"));
                r.setDateDeReserv(rs.getDate("date_de_reserv"));
                r.setDateReserv(rs.getTimestamp("date_reserv"));
                r.setNomcli(rs.getString("nomcli"));
                r.setNomTable(getNomTable(rs.getString("idtable")));
                liste.add(r);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return liste;
    }


    public void ajouter(Reserver r) throws Exception {
        Connection conn = DBUtil.getConnection();
        String sql = "INSERT INTO reserver(idreserv, idtable, date_de_reserv, date_reserv, nomcli) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, r.getIdreserv());
        ps.setString(2, r.getIdtable());
        ps.setDate(3, r.getDateDeReserv());
        ps.setTimestamp(4, r.getDateReserv());
        ps.setString(5, r.getNomcli());
        ps.executeUpdate();
        conn.close();
    }

    public static Reserver findById(String idreserv) throws Exception {
        Connection con = DBUtil.getConnection();
        String sql = "SELECT * FROM reserver WHERE idreserv = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, idreserv);
        ResultSet rs = ps.executeQuery();
        Reserver r = null;
        if (rs.next()) {
            r = new Reserver(
                    rs.getString("idreserv"),
                    rs.getString("idtable"),
                    rs.getDate("date_de_reserv"),
                    rs.getTimestamp("date_reserv"),
                    rs.getString("nomcli")
            );
        }
        rs.close();
        ps.close();
        con.close();
        return r;
    }


    public static void update(Reserver r) throws Exception {
        Connection conn = DBUtil.getConnection();
        String sql = "UPDATE reserver SET idtable = ?, date_de_reserv = ?, date_reserv = ?, nomcli = ? WHERE idreserv = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, r.getIdtable());
        ps.setDate(2, r.getDateDeReserv());
        ps.setTimestamp(3, r.getDateReserv());
        ps.setString(4, r.getNomcli());
        ps.setString(5, r.getIdreserv());
        ps.executeUpdate();
        conn.close();
    }

    public static void delete(String id) throws Exception {
        Connection conn = DBUtil.getConnection();
        String sql = "DELETE FROM reserver WHERE idreserv = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, id);
        ps.executeUpdate();
        conn.close();
    }

    public static void ajouterIdCommande(String idreserv, String idcom) throws Exception {
        String sql = "UPDATE reserver SET idcom = ? WHERE idreserv = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, idcom);
            stmt.setString(2, idreserv);
            stmt.executeUpdate();
        }
    }

}
