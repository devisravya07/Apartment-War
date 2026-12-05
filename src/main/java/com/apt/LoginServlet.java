package com.apt;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String msg = req.getParameter("msg");
        if ("login".equals(msg)) req.setAttribute("error", "Please login first.");
        if ("out".equals(msg)) req.setAttribute("success", "Logged out successfully.");
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id") == null ? "" : req.getParameter("id").trim();
        String password = req.getParameter("password") == null ? "" : req.getParameter("password");
        try {
            List<Map<String, String>> users = DBUtil.query(
                    "SELECT * FROM residents WHERE (resident_id = ? OR email = ?) AND password = ?",
                    id, id, password);
            if (users.isEmpty()) {
                req.setAttribute("error", "Invalid ID/email or password.");
                req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
                return;
            }
            Map<String, String> user = users.get(0);
            HttpSession old = req.getSession(false);
            if (old != null) old.invalidate();
            HttpSession session = req.getSession(true);
            session.setAttribute("residentId", user.get("resident_id"));
            session.setAttribute("name", user.get("name"));
            session.setAttribute("role", user.get("role"));
            if ("MANAGER".equals(user.get("role"))) resp.sendRedirect(req.getContextPath() + "/manager");
            else resp.sendRedirect(req.getContextPath() + "/home");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
