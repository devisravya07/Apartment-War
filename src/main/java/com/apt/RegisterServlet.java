package com.apt;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = val(req, "residentId"), name = val(req, "name"), apt = val(req, "apartmentNo");
        String phone = val(req, "phone"), email = val(req, "email");
        String password = req.getParameter("password") == null ? "" : req.getParameter("password");

        if (id.isEmpty() || name.isEmpty() || apt.isEmpty() || phone.isEmpty() || email.isEmpty() || password.isEmpty()) {
            req.setAttribute("error", "All fields are required.");
        } else {
            try {
                if (!DBUtil.query("SELECT 1 AS x FROM residents WHERE resident_id = ? OR email = ?", id, email).isEmpty()) {
                    req.setAttribute("error", "Resident ID or Email already exists.");
                } else {
                    DBUtil.update("INSERT INTO residents (resident_id, name, apartment_no, phone, email, password, role) "
                            + "VALUES (?, ?, ?, ?, ?, ?, 'RESIDENT')", id, name, apt, phone, email, password);
                    req.setAttribute("success", "Registration successful!");
                }
            } catch (SQLException e) {
                throw new ServletException(e);
            }
        }
        req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
    }

    private static String val(HttpServletRequest req, String name) {
        String v = req.getParameter(name);
        return v == null ? "" : v.trim();
    }
}
