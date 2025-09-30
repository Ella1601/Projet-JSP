package com.example.servlet;

import com.example.dao.ReserverDAO;
import com.example.dao.TableDAO;
import com.example.model.Reserver;

import com.example.model.Table;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@WebServlet("/ajouter-reservation")
public class AjouterReservationServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        TableDAO tableDAO = new TableDAO();
        List<Table> tablesLibres = null;
        try {
            tablesLibres = tableDAO.getTablesLibres();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        request.setAttribute("tables", tablesLibres);
        request.getRequestDispatcher("/ajouter-reservation.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        try {
            String idreserv = request.getParameter("idreserv");
            String idtable = request.getParameter("idtable");
            Date dateDeReserv = Date.valueOf(request.getParameter("date_de_reserv"));
            String dateReservStr = request.getParameter("date_reserv");
            LocalDateTime ldt = LocalDateTime.parse(dateReservStr);
            Timestamp dateReserv = Timestamp.valueOf(ldt);
            String nomcli = request.getParameter("nomcli");

            // Création de l'objet réservation
            Reserver r = new Reserver(idreserv, idtable, dateDeReserv, dateReserv, nomcli);

            // Insertion
            new ReserverDAO().ajouter(r);

            // Redirection
            response.sendRedirect("reserver");

        } catch (Exception e) {
            throw new ServletException("Erreur lors de l'ajout de la réservation", e);
        }
    }
}
