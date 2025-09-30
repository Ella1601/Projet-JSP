package com.example.servlet;

import com.example.dao.TableDAO;
import com.example.model.Table;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/modifier-table")
public class ModifierTableServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idtable = request.getParameter("id");
        try {
            Table table = TableDAO.getTableById(idtable);
            request.setAttribute("table", table);
            request.getRequestDispatcher("/modifier-table.jsp").forward(request, response);
        } catch (Exception e) {
            response.getWriter().println("Erreur chargement : " + e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idtable = request.getParameter("idtable");
        String designation = request.getParameter("designation");
        boolean occupation = request.getParameter("occupation") != null;

        try {
            Table table = new Table(idtable, designation, occupation);
            TableDAO.updateTable(table);
            response.sendRedirect("tables");
        } catch (Exception e) {
            response.getWriter().println("Erreur mise à jour : " + e.getMessage());
        }
    }
}
