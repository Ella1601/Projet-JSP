package com.example.servlet;

import com.example.dao.MenuDAO;
import com.example.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "menuServlet", value = "/menus")
public class MenuServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<Menu> menus = MenuDAO.getAllMenus();
            request.setAttribute("menus", menus);
            request.getRequestDispatcher("/menus.jsp").forward(request, response);
        } catch (Exception e) {
            response.getWriter().println("Erreur : " + e.getMessage());
        }
    }
}
