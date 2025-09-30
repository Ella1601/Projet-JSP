package com.example.dao;

import com.example.model.Commande;
import com.example.model.LigneCommande;
import com.example.utils.DBUtil;

import java.sql.*;
import java.sql.Date;
import java.util.*;

import static com.example.dao.LigneCommandeDAO.insertLigneCommande;

public class CommandeDAO {

    public static void insertCommande(Commande commande) throws Exception {
        String sqlCommande = "INSERT INTO commande (idcom, nomcli, typecom, idtable, datecom) VALUES (?, ?, ?, ?, ?)";
        String sqlLigne = "INSERT INTO ligne_commande (idcom, idplat, quantite) VALUES (?, ?, ?)";
        String sqlUpdateTable = "UPDATE table1 SET occupation = true WHERE idtable = ?";

        try (Connection conn = DBUtil.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement stmtCom = conn.prepareStatement(sqlCommande);
                 PreparedStatement stmtLigne = conn.prepareStatement(sqlLigne);
                 PreparedStatement stmtUpdateTable = conn.prepareStatement(sqlUpdateTable)) {

                // Insertion de la commande
                stmtCom.setString(1, commande.getIdcom());
                stmtCom.setString(2, commande.getNomcli());
                stmtCom.setString(3, commande.getTypecom());
                if (commande.getIdtable() == null) {
                    stmtCom.setNull(4, java.sql.Types.VARCHAR);
                } else {
                    stmtCom.setString(4, commande.getIdtable());
                }
                stmtCom.setDate(5, new java.sql.Date(commande.getDatecom().getTime()));
                stmtCom.executeUpdate();

                // Insertion des lignes de commande
                for (LigneCommande ligne : commande.getLignes()) {
                    stmtLigne.setString(1, commande.getIdcom());
                    stmtLigne.setString(2, ligne.getIdplat());
                    stmtLigne.setInt(3, ligne.getQuantite());
                    stmtLigne.executeUpdate();
                }

                // Mise à jour de l'occupation si commande sur table
                if ("commande sur table".equalsIgnoreCase(commande.getTypecom()) && commande.getIdtable() != null) {
                    stmtUpdateTable.setString(1, commande.getIdtable());
                    stmtUpdateTable.executeUpdate();
                }

                conn.commit();
            } catch (Exception e) {
                conn.rollback();
                throw e;
            }
        }
    }


    public static List<Commande> getAllCommandes() throws Exception {
        List<Commande> commandes = new ArrayList<>();
        String sql = "SELECT c.*, t.designation AS nomTable " +
                "FROM commande c " +
                "LEFT JOIN table1 t ON c.idtable = t.idtable"; // remplace "table" si nécessaire

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Commande c = new Commande(
                        rs.getString("idcom"),
                        rs.getString("nomcli"),
                        rs.getString("typecom"),
                        rs.getString("idtable"),
                        rs.getDate("datecom"),
                        rs.getBoolean("etat")

                );
                c.setNomTable(rs.getString("nomTable")); // Affecte la désignation de la table

                List<LigneCommande> lignes = LigneCommandeDAO.findByCommandeId(c.getIdcom());
                c.setLignes(lignes);

                commandes.add(c); // Ajoute la commande à la liste
            }
        }
        return commandes;
    }

    public static Commande findById(String idcom) throws Exception {
        String sql = "SELECT * FROM commande WHERE idcom = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, idcom);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Commande commande = new Commande();
                    commande.setIdcom(rs.getString("idcom"));
                    commande.setNomcli(rs.getString("nomcli"));
                    commande.setTypecom(rs.getString("typecom"));
                    commande.setIdtable(rs.getString("idtable"));
                    commande.setDatecom(rs.getDate("datecom"));
                    commande.setNomTable(getNomTable(rs.getString("idtable")));
                    return commande;
                } else {
                    return null;
                }
            }
        } catch (Exception e) {
            return null;
        }
    }


    public static void updateCommande(Commande commande) throws Exception {
        String sql = "UPDATE commande SET nomcli=?, typecom=?, idtable=?, datecom=? WHERE idcom=?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, commande.getNomcli());
            stmt.setString(2, commande.getTypecom());
            if (commande.getIdtable() != null && !commande.getIdtable().isEmpty()) {
                stmt.setString(3, commande.getIdtable());
            } else {
                stmt.setNull(3, java.sql.Types.VARCHAR);
            }
            stmt.setDate(4, new java.sql.Date(commande.getDatecom().getTime()));
            stmt.setString(5, commande.getIdcom());

            stmt.executeUpdate();

            // Réinsertion des lignes
            for (LigneCommande ligne : commande.getLignes()) {
                insertLigneCommande(ligne);
            }
        }
    }

    public static void deleteByCommandeId(String idcom) {
        Connection conn = null;
        PreparedStatement stmt1 = null;
        PreparedStatement stmt2 = null;

        try {
            conn = DBUtil.getConnection();

            // Supprimer d'abord les lignes de la commande
            String sql1 = "DELETE FROM ligne_commande WHERE idcom = ?";
            stmt1 = conn.prepareStatement(sql1);
            stmt1.setString(1, idcom);
            stmt1.executeUpdate();

            // Puis la commande elle-même
            String sql2 = "DELETE FROM commande WHERE idcom = ?";
            stmt2 = conn.prepareStatement(sql2);
            stmt2.setString(1, idcom);
            stmt2.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static double getRecetteTotale() throws Exception {
        String sql = "SELECT SUM(lc.quantite * m.pu) AS total " +
                "FROM ligne_commande lc " +
                "JOIN menu m ON lc.idplat = m.idplat";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble("total");
            }
        }

        return 0.0;
    }

    public static List<Map<String, Object>> getTopPlatsVendus() throws Exception {
        List<Map<String, Object>> result = new ArrayList<>();

        String sql = "SELECT m.nomplat, SUM(lc.quantite) AS total_vendus " +
                "FROM ligne_commande lc " +
                "JOIN menu m ON lc.idplat = m.idplat " +
                "GROUP BY m.nomplat " +
                "ORDER BY total_vendus DESC " +
                "LIMIT 10";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                row.put("nomplat", rs.getString("nomplat"));
                row.put("total_vendus", rs.getInt("total_vendus"));
                result.add(row);
            }
        }

        return result;
    }

    public static Map<String, Double> getRecettesDes6DerniersMois() throws SQLException {
        Map<String, Double> recettesParMois = new LinkedHashMap<>();

        String sql =
                "SELECT TO_CHAR(c.datecom, 'YYYY-MM') AS mois, " +
                        "SUM(p.pu * lc.quantite) AS recette " +
                        "FROM commande c " +
                        "JOIN ligne_commande lc ON c.idcom = lc.idcom " +
                        "JOIN menu p ON lc.idplat = p.idplat " +
                        "WHERE c.datecom >= CURRENT_DATE - INTERVAL '6 months' " +
                        "GROUP BY mois " +
                        "ORDER BY mois;";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String mois = rs.getString("mois");
                double recette = rs.getDouble("recette");
                recettesParMois.put(mois, recette);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return recettesParMois;
    }

    public List<Commande> getCommandesFiltrees(String nomcli, Date dateUnique, Date dateDebut, Date dateFin) {
        List<Commande> commandes = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM commande WHERE 1=1");

        if (nomcli != null && !nomcli.isEmpty()) {
            sql.append(" AND LOWER(nomcli) LIKE LOWER(?)");
        }
        if (dateUnique != null) {
            sql.append(" AND datecom = ?");
        } else if (dateDebut != null && dateFin != null) {
            sql.append(" AND datecom BETWEEN ? AND ?");
        }

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            int index = 1;
            if (nomcli != null && !nomcli.isEmpty()) {
                stmt.setString(index++, "%" + nomcli + "%");
            }
            if (dateUnique != null) {
                stmt.setDate(index++, dateUnique);
            } else if (dateDebut != null && dateFin != null) {
                stmt.setDate(index++, dateDebut);
                stmt.setDate(index++, dateFin);
            }

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Commande c = new Commande();
                c.setIdcom(rs.getString("idcom"));
                c.setNomcli(rs.getString("nomcli"));
                c.setTypecom(rs.getString("typecom"));
                c.setIdtable(rs.getString("idtable"));
                c.setDatecom(rs.getDate("datecom"));
                c.setNomTable(getNomTable(rs.getString("idtable")));
                c.setLignes(getLignesCommande(rs.getString("idcom")));
                c.setEtat(rs.getBoolean("etat"));

                commandes.add(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return commandes;
    }


    private static List<LigneCommande> getLignesCommande(String idcom) throws SQLException {
        List<LigneCommande> lignes = new ArrayList<>();

        String sql = "SELECT lc.idplat, p.nomplat, lc.quantite, p.pu\n" +
                "FROM ligne_commande lc\n" +
                "JOIN menu p ON lc.idplat = p.idplat\n" +
                "WHERE lc.idcom = ?\n";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, idcom);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                LigneCommande ligne = new LigneCommande();
                ligne.setIdplat(rs.getString("idplat"));
                ligne.setNomplat(rs.getString("nomplat"));
                ligne.setQuantite(rs.getInt("quantite"));
                ligne.setPu(rs.getInt("pu"));
                lignes.add(ligne);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return lignes;
    }

    static String getNomTable(String idtable) throws SQLException {
        if (idtable == null || idtable.isEmpty()) return null;

        String sql = "SELECT designation FROM table1 WHERE idtable = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, idtable);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("designation");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    public static void marquerCommePayee(String idcom) throws Exception {
        Connection conn = null;
        PreparedStatement stmt = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE commande SET etat = TRUE WHERE idcom = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, idcom);
            stmt.executeUpdate();
        } finally {
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        }
    }

}
