package com.apt;

import java.sql.*;
import java.util.*;

public class DBUtil {

    static final String URL =
            "jdbc:mysql://localhost:3306/aptdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Kolkata";

    static final String USER = "root";
    static final String PASS = "your_db_password";


    public static final List<String> CATEGORIES = List.of("Plumbing", "Electrical", "Carpentry", "Appliance", "Other");
    public static final List<String> PRIORITIES = List.of("Low", "Medium", "High");
    public static final List<String> STATUSES   = List.of("Pending", "In Progress", "Resolved", "Rejected");

    public static Connection get() throws SQLException {
        try {
            Class.forName(URL.startsWith("jdbc:h2") ? "org.h2.Driver" : "com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(e);
        }
        return DriverManager.getConnection(URL, USER, PASS);
    }



    public static List<Map<String, String>> query(String sql, Object... args) throws SQLException {
        try (Connection c = get(); PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 0; i < args.length; i++) ps.setObject(i + 1, args[i]);
            try (ResultSet rs = ps.executeQuery()) {
                ResultSetMetaData md = rs.getMetaData();
                List<Map<String, String>> list = new ArrayList<>();
                while (rs.next()) {
                    Map<String, String> row = new HashMap<>();
                    for (int i = 1; i <= md.getColumnCount(); i++) {
                        row.put(md.getColumnLabel(i).toLowerCase(), rs.getString(i));
                    }
                    list.add(row);
                }
                return list;
            }
        }
    }


    public static int update(String sql, Object... args) throws SQLException {
        try (Connection c = get(); PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 0; i < args.length; i++) ps.setObject(i + 1, args[i]);
            return ps.executeUpdate();
        }
    }


    public static void init() throws SQLException {
        update("CREATE TABLE IF NOT EXISTS residents ("
                + "resident_id VARCHAR(20) PRIMARY KEY, name VARCHAR(100) NOT NULL, "
                + "apartment_no VARCHAR(20) NOT NULL, phone VARCHAR(15) NOT NULL, "
                + "email VARCHAR(100) NOT NULL UNIQUE, password VARCHAR(50) NOT NULL, "
                + "role VARCHAR(10) DEFAULT 'RESIDENT')");
        update("CREATE TABLE IF NOT EXISTS requests ("
                + "id BIGINT AUTO_INCREMENT PRIMARY KEY, resident_id VARCHAR(20) NOT NULL, "
                + "category VARCHAR(40) NOT NULL, description VARCHAR(1000) NOT NULL, "
                + "priority VARCHAR(10) NOT NULL, status VARCHAR(20) DEFAULT 'Pending', "
                + "submit_date DATE NOT NULL, remarks VARCHAR(1000), "
                + "FOREIGN KEY (resident_id) REFERENCES residents(resident_id))");
        if (query("SELECT 1 AS x FROM residents WHERE resident_id = ?", "MGR001").isEmpty()) {
            update("INSERT INTO residents (resident_id, name, apartment_no, phone, email, password, role) "
                    + "VALUES ('MGR001', 'Manager', 'OFFICE', '9999999999', 'manager@apt.com', 'manager123', 'MANAGER')");
        }
    }
}
