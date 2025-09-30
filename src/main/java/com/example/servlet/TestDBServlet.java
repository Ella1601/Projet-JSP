package com.example.servlet;

import com.example.utils.DBUtil; // Ce fichier doit exister et contenir une méthode getConnection()

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

import java.io.IOException;
import java.sql.Connection;

@WebServlet(name = "testDBServlet", value = "/testdb")
public class TestDBServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain"); // Optionnel, pour afficher du texte brut

        try (Connection conn = DBUtil.getConnection()) {
            response.getWriter().println("Connexion réussie à PostgreSQL !");
        } catch (Exception e) {
            response.getWriter().println("Erreur de connexion : " + e.getMessage());
        }
    }
}
