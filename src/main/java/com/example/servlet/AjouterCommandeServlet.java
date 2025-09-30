package com.example.servlet;

import com.example.dao.CommandeDAO;
import com.example.dao.MenuDAO;
import com.example.dao.ReserverDAO;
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
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@WebServlet(name = "ajouterCommandeServlet", value = "/ajouter-commande")
public class AjouterCommandeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            MenuDAO menuDAO = new MenuDAO();
            TableDAO tableDAO = new TableDAO();

            List<Menu> menus = menuDAO.findAll();
            List<Table> tablesLibres = tableDAO.getTablesLibres();

            // Récupérer les paramètres depuis l'URL si appel depuis réservation
            String nomcli = request.getParameter("nomcli");
            String idtable = request.getParameter("idtable");

            request.setAttribute("menus", menus);
            request.setAttribute("tables", tablesLibres);

            if (nomcli != null) request.setAttribute("nomcli", nomcli);
            if (idtable != null) request.setAttribute("idtable", idtable);

            request.getRequestDispatcher("ajouter-commande.jsp").forward(request, response);

        } catch (Exception e) {
            throw new ServletException("Erreur lors du chargement des données", e);
        }
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idcom = request.getParameter("idcom");
        String nomcli = request.getParameter("nomcli");
        String typecom = request.getParameter("typecom");
        String idtable = request.getParameter("idtable");
        String datecomStr = request.getParameter("datecom");
        String idreserv = request.getParameter("idreserv");

        if (typecom.equals("a emporter") || idtable == null || idtable.trim().isEmpty()) {
            idtable = null; // ✅ important : mettre à null si ce n'est pas sur table
        }

        String[] idplats = request.getParameterValues("idplat");

        try {
            Date datecom = new SimpleDateFormat("yyyy-MM-dd").parse(datecomStr);
            List<LigneCommande> lignes = new ArrayList<>();
            for (String idplat : idplats) {
                String qStr = request.getParameter("quantite_" + idplat);
                int quantite = (qStr != null) ? Integer.parseInt(qStr) : 1;
                lignes.add(new LigneCommande(idcom, idplat, quantite));
            }

            Commande commande = new Commande(idcom, nomcli, typecom, idtable, datecom);
            commande.setLignes(lignes);
            CommandeDAO.insertCommande(commande);

            if (idreserv != null && !idreserv.isEmpty()) {
                try {
                    // Tu peux créer une méthode dans ReserverDAO pour mettre à jour l'idcom
                    ReserverDAO.ajouterIdCommande(idreserv, idcom);
                } catch (Exception e) {
                    e.printStackTrace(); // ou log plus propre
                }
            }

            response.sendRedirect("liste-commandes");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }


}
