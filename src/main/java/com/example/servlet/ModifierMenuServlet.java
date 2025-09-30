package com.example.servlet;

import com.example.dao.MenuDAO;
import com.example.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/modifier-menu")
public class ModifierMenuServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idplat = request.getParameter("id");
        try {
            Menu menu = MenuDAO.getMenuById(idplat);
            request.setAttribute("menu", menu);
            request.getRequestDispatcher("/modifier-menu.jsp").forward(request, response);
        } catch (Exception e) {
            response.getWriter().println("Erreur chargement : " + e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idplat = request.getParameter("idplat");
        String nomplat = request.getParameter("nomplat");
        int pu = Integer.parseInt(request.getParameter("pu"));

        try {
            Menu menu = new Menu(idplat, nomplat, pu);
            MenuDAO.updateMenu(menu);
            response.sendRedirect("menus");
        } catch (Exception e) {
            response.getWriter().println("Erreur mise à jour : " + e.getMessage());
        }
    }
}
