package com.apt;

import org.apache.catalina.Context;
import org.apache.catalina.WebResourceRoot;
import org.apache.catalina.startup.Tomcat;
import org.apache.catalina.webresources.DirResourceSet;
import org.apache.catalina.webresources.StandardRoot;

import java.io.File;

/**
 * Click the green Run arrow next to main() to start the app inside IntelliJ.
 * (No Tomcat install needed.)  Then open http://localhost:8080/apartment/
 */
public class RunApp {
    public static void main(String[] args) throws Exception {
        Tomcat tomcat = new Tomcat();
        tomcat.setBaseDir("target/tomcat");
        tomcat.setPort(8080);
        tomcat.getConnector();

        Context ctx = tomcat.addWebapp("/apartment", new File("src/main/webapp").getAbsolutePath());

        // make Tomcat see the compiled servlets, filter, listener
        WebResourceRoot resources = new StandardRoot(ctx);
        resources.addPreResources(new DirResourceSet(resources, "/WEB-INF/classes",
                new File("target/classes").getAbsolutePath(), "/"));
        ctx.setResources(resources);

        tomcat.start();
        System.out.println("\n>>> OPEN:  http://localhost:8080/apartment/");
        System.out.println(">>> Manager login: MGR001 / manager123\n");
        tomcat.getServer().await();
    }
}
