package com.example.servlet;

import com.example.dao.ReserverDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/supprimer-reservation")
public class SupprimerReservationServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idreserv = request.getParameter("id");
        try {
            ReserverDAO.delete(idreserv);
            response.sendRedirect("reservers.jsp");
        } catch (Exception e) {
            response.getWriter().println("Erreur suppression : " + e.getMessage());
        }
    }
}

