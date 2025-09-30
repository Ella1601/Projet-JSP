package com.example.servlet;

import com.example.model.Commande;
import com.example.dao.CommandeDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "listeCommandeServlet", value="/liste-commandes")
public class ListeCommandesServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            List<Commande> commandes = CommandeDAO.getAllCommandes();
            double recetteTotale = CommandeDAO.getRecetteTotale();
            request.setAttribute("recetteTotale", recetteTotale);
            request.setAttribute("commandes", commandes);
            request.getRequestDispatcher("/liste-commandes.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}

