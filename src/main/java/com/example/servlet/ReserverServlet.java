package com.example.servlet;

import com.example.dao.ReserverDAO;
import com.example.model.Reserver;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "reserverServlet", value = "/reserver")
public class ReserverServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<Reserver> reservers = ReserverDAO.getAllReservations();
            request.setAttribute("reservers", reservers);
            request.getRequestDispatcher("/reserver.jsp").forward(request, response);
        } catch (Exception e) {
            response.getWriter().println("Erreur : " + e.getMessage());
        }
    }
}
