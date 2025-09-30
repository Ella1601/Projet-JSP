package com.example.servlet;

import com.example.dao.ReserverDAO;
import com.example.model.Reserver;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

@WebServlet("/liste-reservations")
public class RechercherReservationsServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String nomcli = request.getParameter("nomcli");
        String dateUniqueStr = request.getParameter("dateUnique");
        String dateDebutStr = request.getParameter("dateDebut");
        String dateFinStr = request.getParameter("dateFin");

        // Format avec date + heure
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Timestamp dateUnique = null;
        Timestamp dateDebut = null;
        Timestamp dateFin = null;

        try {
            if (dateUniqueStr != null && !dateUniqueStr.isEmpty()) {
                Date parsed = sdf.parse(dateUniqueStr);
                dateUnique = new Timestamp(parsed.getTime());
            }
            if (dateDebutStr != null && !dateDebutStr.isEmpty()) {
                Date parsed = sdf.parse(dateDebutStr);
                dateDebut = new Timestamp(parsed.getTime());
            }
            if (dateFinStr != null && !dateFinStr.isEmpty()) {
                Date parsed = sdf.parse(dateFinStr);
                dateFin = new Timestamp(parsed.getTime());
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }

        List<Reserver> reservers = ReserverDAO.getReservationsFiltrees(nomcli, dateUnique, dateDebut, dateFin);

        request.setAttribute("reservers", reservers);
        request.getRequestDispatcher("reserver.jsp").forward(request, response);
    }
}
