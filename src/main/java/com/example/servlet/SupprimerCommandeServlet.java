package com.example.servlet;

import com.example.dao.CommandeDAO;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet("/supprimer-commande")
public class SupprimerCommandeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idcom = request.getParameter("idcom");

        if (idcom != null && !idcom.isEmpty()) {
            CommandeDAO dao = new CommandeDAO();
            dao.deleteByCommandeId(idcom); // ⬅️ On supprime la commande et ses lignes
        }

        response.sendRedirect("liste-commandes"); // ⬅️ Rediriger vers la liste
    }
}
