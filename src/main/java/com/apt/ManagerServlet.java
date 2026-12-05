package com.apt;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/manager")
public class ManagerServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String category = req.getParameter("category");
        String priority = req.getParameter("priority");
        String status = req.getParameter("status");

        StringBuilder sql = new StringBuilder(
                "SELECT r.*, s.name FROM requests r JOIN residents s ON r.resident_id = s.resident_id WHERE 1=1");
        List<Object> args = new ArrayList<>();
        if (notBlank(category)) { sql.append(" AND r.category = ?"); args.add(category); }
        if (notBlank(priority)) { sql.append(" AND r.priority = ?"); args.add(priority); }
        if (notBlank(status))   { sql.append(" AND r.status = ?");   args.add(status); }
        sql.append(" ORDER BY r.id DESC");

        String msg = req.getParameter("msg");
        if ("updated".equals(msg)) req.setAttribute("success", "Request updated successfully.");
        if ("notfound".equals(msg)) req.setAttribute("error", "Request not found.");
        if ("invalid".equals(msg)) req.setAttribute("error", "Invalid status.");

        try {
            req.setAttribute("requests", DBUtil.query(sql.toString(), args.toArray()));
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        req.setAttribute("categories", DBUtil.CATEGORIES);
        req.setAttribute("priorities", DBUtil.PRIORITIES);
        req.setAttribute("statuses", DBUtil.STATUSES);
        req.getRequestDispatcher("/WEB-INF/views/manager.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String status = req.getParameter("status");
        String remarks = req.getParameter("remarks") == null ? "" : req.getParameter("remarks").trim();
        String result;
        try {
            long id = Long.parseLong(req.getParameter("id"));
            if (!DBUtil.STATUSES.contains(status)) {
                result = "invalid";
            } else {
                int rows = DBUtil.update("UPDATE requests SET status = ?, remarks = ? WHERE id = ?", status, remarks, id);
                result = rows == 0 ? "notfound" : "updated";
            }
        } catch (NumberFormatException e) {
            result = "notfound";
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        resp.sendRedirect(req.getContextPath() + "/manager?msg=" + result);
    }

    private static boolean notBlank(String s) {
        return s != null && !s.isBlank();
    }
}
