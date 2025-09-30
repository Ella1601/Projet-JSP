package com.example.servlet;

import com.example.dao.MenuDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/supprimer-menu")
public class SupprimerMenuServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idplat = request.getParameter("id");
        try {
            MenuDAO.deleteMenu(idplat);
            response.sendRedirect("menus");
        } catch (Exception e) {
            response.getWriter().println("Erreur suppression : " + e.getMessage());
        }
    }
}
