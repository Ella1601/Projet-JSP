package com.example.servlet;

import com.example.dao.TableDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/supprimer-table")
public class SupprimerTableServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idtable = request.getParameter("id");
        try {
            TableDAO.deleteTable(idtable);
            response.sendRedirect("tables");
        } catch (Exception e) {
            response.getWriter().println("Erreur suppression : " + e.getMessage());
        }
    }
}
