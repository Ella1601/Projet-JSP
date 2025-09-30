package com.example.servlet;

import com.example.dao.MenuDAO;
import com.example.model.Menu;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/rechercher-menu")
public class RechercherMenuServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String motCle = request.getParameter("motCle");
        try {
            List<Menu> menus = new MenuDAO().rechercherParNom(motCle);
            request.setAttribute("menus", menus);
            request.getRequestDispatcher("menus.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException("Erreur lors de la recherche des menus", e);
        }
    }
}


