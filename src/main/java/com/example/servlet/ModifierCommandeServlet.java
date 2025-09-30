package com.example.servlet;

import com.example.dao.CommandeDAO;
import com.example.dao.LigneCommandeDAO;
import com.example.dao.MenuDAO;
import com.example.dao.TableDAO;
import com.example.model.Commande;
import com.example.model.LigneCommande;
import com.example.model.Menu;
import com.example.model.Table;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;


@WebServlet("/modifier-commande")
public class ModifierCommandeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idcom = req.getParameter("idcom");

        try {
            Commande commande = CommandeDAO.findById(idcom);
            List<LigneCommande> lignes = LigneCommandeDAO.findByCommandeId(idcom);
            List<Menu> menus = MenuDAO.findAll();
            List<Table> tables = TableDAO.getTablesLibres();

            req.setAttribute("commande", commande);
            req.setAttribute("lignes", lignes);
            req.setAttribute("menus", menus);
            req.setAttribute("tables", tables);

            req.getRequestDispatcher("/modifier-commande.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException("Erreur lors du chargement de la commande.", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idcom = req.getParameter("idcom");
        String nomcli = req.getParameter("nomcli");
        String typecom = req.getParameter("typecom");
        String idtable = req.getParameter("idtable");
        if ("a emporter".equals(typecom)) {
            idtable = null; // pas de table pour emporter
        }

        String dateStr = req.getParameter("datecom");

        try {
            Date datecom = new SimpleDateFormat("yyyy-MM-dd").parse(dateStr);

            Commande commande = new Commande();
            commande.setIdcom(idcom);
            commande.setNomcli(nomcli);
            commande.setTypecom(typecom);
            commande.setIdtable(idtable);
            commande.setDatecom(datecom);

            // Supprimer les anciennes lignes de commande
            LigneCommandeDAO.deleteByCommandeId(idcom);

            // Lire les plats sélectionnés
            String[] idplats = req.getParameterValues("idplat");
            List<LigneCommande> lignes = new ArrayList<>();

            if (idplats != null) {
                for (String idplat : idplats) {
                    String qtyStr = req.getParameter("quantite_" + idplat);
                    if (qtyStr != null && !qtyStr.isEmpty()) {
                        int quantite = Integer.parseInt(qtyStr);

                        LigneCommande ligne = new LigneCommande();
                        ligne.setIdcom(idcom);
                        ligne.setIdplat(idplat);
                        ligne.setQuantite(quantite);

                        lignes.add(ligne);
                    }
                }
            }

            commande.setLignes(lignes);

            // Mise à jour de la commande et insertion des lignes
            CommandeDAO.updateCommande(commande);

            resp.sendRedirect("liste-commandes");
        } catch (Exception e) {
            throw new ServletException("Erreur lors de la mise à jour de la commande.", e);
        }
    }
}
