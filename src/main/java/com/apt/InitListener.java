package com.apt;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class InitListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent e) {
        try {
            DBUtil.init();
            System.out.println(">>> Database ready. Manager login: MGR001 / manager123");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
