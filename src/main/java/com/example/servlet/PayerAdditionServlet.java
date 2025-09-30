package com.example.servlet;

import com.example.dao.TableDAO;
import com.example.dao.CommandeDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/payer-addition")
public class PayerAdditionServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idtable = request.getParameter("idtable");
        String typecom = request.getParameter("typecom");
        String idcom = request.getParameter("idcom");

        try {
            if ("commande sur table".equalsIgnoreCase(typecom) && idtable != null && !idtable.isEmpty()) {
                // 1. Libérer la table
                TableDAO.rendreLibre(idtable);
            }

            // 2. Marquer la commande comme payée
            CommandeDAO.marquerCommePayee(idcom);

            // (facultatif) Marquer dans la session que cette commande est payée
            request.getSession().setAttribute("commandePayee_" + idcom, true);

            // 3. Redirection
            response.sendRedirect("liste-commandes");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Erreur lors du paiement de l'addition.");
            request.getRequestDispatcher("liste-commande.jsp").forward(request, response);
        }
    }
}

