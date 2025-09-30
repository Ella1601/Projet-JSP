package com.example.servlet;

import com.example.dao.MenuDAO;
import com.example.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet(name = "ajouterMenuServlet", value = "/ajouter-menu")
public class AjouterMenuServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/ajouter-menu.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idplat = request.getParameter("idplat");
        String nomplat = request.getParameter("nomplat");
        int pu = Integer.parseInt(request.getParameter("pu"));

        try {
            Menu newMenu = new Menu(idplat, nomplat, pu);
            MenuDAO.insertMenu(newMenu);
            response.sendRedirect("menus"); // Retour à la liste
        } catch (Exception e) {
            response.getWriter().println("Erreur d'insertion : " + e.getMessage());
        }
    }
}
