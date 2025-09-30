package com.example.servlet;

import com.example.dao.CommandeDAO;
import com.example.model.Commande;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

@WebServlet("/rechercher-commande")
public class RechercherCommandeServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nomcli = request.getParameter("nomcli");
        String dateUniqueStr = request.getParameter("dateUnique");
        String dateDebutStr = request.getParameter("dateDebut");
        String dateFinStr = request.getParameter("dateFin");

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        java.sql.Date dateUnique = null;
        java.sql.Date dateDebut = null;
        java.sql.Date dateFin = null;

        try {
            if (dateUniqueStr != null && !dateUniqueStr.isEmpty()) {
                java.util.Date parsed = sdf.parse(dateUniqueStr);
                dateUnique = new java.sql.Date(parsed.getTime());
            }
            if (dateDebutStr != null && !dateDebutStr.isEmpty()) {
                java.util.Date parsed = sdf.parse(dateDebutStr);
                dateDebut = new java.sql.Date(parsed.getTime());
            }
            if (dateFinStr != null && !dateFinStr.isEmpty()) {
                java.util.Date parsed = sdf.parse(dateFinStr);
                dateFin = new java.sql.Date(parsed.getTime());
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }

// Appel DAO
        CommandeDAO dao = new CommandeDAO();
        List<Commande> commandes = dao.getCommandesFiltrees(nomcli, dateUnique, dateDebut, dateFin);

        double recetteTotale = 0;
        try {
            recetteTotale = dao.getRecetteTotale();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        request.setAttribute("commandes", commandes);
        request.setAttribute("recetteTotale", recetteTotale);

        request.getRequestDispatcher("liste-commandes.jsp").forward(request, response);
    }
}
