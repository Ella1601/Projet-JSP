package com.example.servlet;

import com.example.dao.TableDAO;
import com.example.model.Table;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "tableServlet", value = "/tables")
public class TableServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<Table> tables = TableDAO.getAllTables();
            request.setAttribute("tables", tables);
            request.getRequestDispatcher("/tables.jsp").forward(request, response);
        } catch (Exception e) {
            response.getWriter().println("Erreur : " + e.getMessage());
        }
    }
}
