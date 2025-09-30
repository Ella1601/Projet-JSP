package com.example.servlet;

import com.example.dao.CommandeDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@WebServlet("/statistiques")
public class StatistiqueServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            double recetteTotale = CommandeDAO.getRecetteTotale();
            List<Map<String, Object>> topPlats = CommandeDAO.getTopPlatsVendus();

            request.setAttribute("recetteTotale", recetteTotale);
            request.setAttribute("topPlats", topPlats);

            request.getRequestDispatcher("statistiques.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("message", "Erreur lors du chargement des statistiques.");
            request.getRequestDispatcher("statistiques.jsp").forward(request, response);
        }
    }
}
