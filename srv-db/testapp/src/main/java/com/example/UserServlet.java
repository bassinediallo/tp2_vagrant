package com.example;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/users")
public class UserServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final String jdbcURL =
            "jdbc:mysql://192.168.15.11:3306/testdb?useSSL=false&serverTimezone=UTC";
    private final String jdbcUser = "appuser";
    private final String jdbcPassword = "userpassword";
    @Override
    public void init() throws ServletException {
        try {
            // Charger explicitement le driver MySQL 8
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver MySQL chargé avec succès !");
        } catch (ClassNotFoundException e) {
            throw new ServletException("Impossible de charger le driver JDBC", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h1>Liste des utilisateurs</h1>");

        try (Connection conn = DriverManager.getConnection(jdbcURL, jdbcUser, jdbcPassword);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM users")) {

            out.println("<ul>");
            while (rs.next()) {
                out.println("<li>" +
                        rs.getString("name") + " - " +
                        rs.getString("email") +
                        "</li>");
            }
            out.println("</ul>");

        } catch (Exception e) {
            out.println("<p style='color:red;'>Erreur DB : " + e.getMessage() + "</p>");
            e.printStackTrace();
        }

        out.println("<br><a href='index.html'>Retour</a>");
        out.println("</body></html>");
    }
}