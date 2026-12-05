package com.apt;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.SQLException;


@WebServlet({"/home", "/submit", "/myrequests"})
public class ResidentServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();
        try {
            if (path.equals("/submit")) {
                setLists(req);
                req.getRequestDispatcher("/WEB-INF/views/submit.jsp").forward(req, resp);
            } else if (path.equals("/myrequests")) {
                String residentId = (String) req.getSession().getAttribute("residentId");
                req.setAttribute("requests",
                        DBUtil.query("SELECT * FROM requests WHERE resident_id = ? ORDER BY id DESC", residentId));
                req.getRequestDispatcher("/WEB-INF/views/myrequests.jsp").forward(req, resp);
            } else {
                req.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(req, resp);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!req.getServletPath().equals("/submit")) {
            resp.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
            return;
        }
        String category = req.getParameter("category") == null ? "" : req.getParameter("category");
        String description = req.getParameter("description") == null ? "" : req.getParameter("description").trim();
        String priority = req.getParameter("priority") == null ? "" : req.getParameter("priority");

        setLists(req);
        if (!DBUtil.CATEGORIES.contains(category) || description.isEmpty() || !DBUtil.PRIORITIES.contains(priority)) {
            req.setAttribute("error", "Please fill all fields correctly.");
        } else {
            try {
                DBUtil.update("INSERT INTO requests (resident_id, category, description, priority, status, submit_date) "
                                + "VALUES (?, ?, ?, ?, 'Pending', CURRENT_DATE)",
                        req.getSession().getAttribute("residentId"), category, description, priority);
                req.setAttribute("success", "Request submitted with status Pending.");
            } catch (SQLException e) {
                throw new ServletException(e);
            }
        }
        req.getRequestDispatcher("/WEB-INF/views/submit.jsp").forward(req, resp);
    }

    private void setLists(HttpServletRequest req) {
        req.setAttribute("categories", DBUtil.CATEGORIES);
        req.setAttribute("priorities", DBUtil.PRIORITIES);
    }
}
