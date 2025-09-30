package com.example.servlet;

import com.example.dao.CommandeDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Map;

@WebServlet("/histogramme")
public class HistogrammeRecettesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Map<String, Double> recettesParMois = CommandeDAO.getRecettesDes6DerniersMois();
            request.setAttribute("recettesParMois", recettesParMois);
            request.getRequestDispatcher("/histogramme.jsp").forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Erreur lors de la récupération des recettes", e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
