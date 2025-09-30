package com.example.servlet;

import com.example.dao.TableDAO;
import com.example.model.Table;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet(name = "ajouterTableServlet", value = "/ajouter-table")
public class AjouterTableServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/ajouter-table.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idtable = request.getParameter("idtable");
        String designation = request.getParameter("designation");

        try {
            Table newTable = new Table(idtable, designation, false);
            TableDAO.insertTable(newTable);
            response.sendRedirect("tables"); // Retour à la liste
        } catch (Exception e) {
            response.getWriter().println("Erreur d'insertion : " + e.getMessage());
        }
    }
}
