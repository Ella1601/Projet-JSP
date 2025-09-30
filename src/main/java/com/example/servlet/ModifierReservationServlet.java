package com.example.servlet;

import com.example.dao.ReserverDAO;
import com.example.dao.TableDAO;
import com.example.model.Reserver;

import com.example.model.Table;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@WebServlet("/modifier-reservation")
public class ModifierReservationServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idreserv = request.getParameter("id");

        try {
            Reserver reservation = ReserverDAO.findById(idreserv);
            List<Table> tablesLibres = TableDAO.getTablesLibres(); // tables non occupées

            // Ajoute aussi la table actuellement liée à cette réservation (au cas où elle n’est pas libre)
            Table tableActuelle = TableDAO.getTableById(reservation.getIdtable());
            if (tableActuelle != null && !tableActuelle.isOccupation()) {
                // Elle est déjà dans la liste
            } else if (tableActuelle != null) {
                tablesLibres.add(0, tableActuelle); // l’ajouter au début
            }

            request.setAttribute("reservation", reservation);
            request.setAttribute("tablesLibres", tablesLibres);
        } catch (Exception e) {
            e.printStackTrace();
        }

        RequestDispatcher dispatcher = request.getRequestDispatcher("modifier-reservation.jsp");
        dispatcher.forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String idreserv = request.getParameter("idreserv");
            String idtable = request.getParameter("idtable");
            Date dateDeReserv = Date.valueOf(request.getParameter("date_de_reserv"));

            String dateReservStr = request.getParameter("date_reserv");
            LocalDateTime ldt = LocalDateTime.parse(dateReservStr);
            Timestamp dateReserv = Timestamp.valueOf(ldt);

            String nomcli = request.getParameter("nomcli");

            Reserver r = new Reserver(idreserv, idtable, dateDeReserv, dateReserv, nomcli);
            new ReserverDAO().update(r);

            response.sendRedirect("reserver"); // ou vers une autre page de confirmation
        } catch (Exception e) {
            throw new ServletException("Erreur lors de la modification de la réservation", e);
        }
    }
}
