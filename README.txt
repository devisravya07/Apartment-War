APARTMENT MAINTENANCE REQUEST SYSTEM  (Servlet + JSP, packaged as WAR)

NEED: JDK 17+ and IntelliJ IDEA (Community or Ultimate). Internet for first Maven import.

=== A) RUN IN INTELLIJ (easiest, no Tomcat install) ===
1. File > Open > select the "apartment-war" folder (pom.xml inside) > Open as Project.
2. Wait until Maven finishes importing (bottom progress bar). Set Project SDK = JDK 17+.
3. Open  src/test/java/com/apt/RunApp.java  and click the green arrow next to main() > Run.
4. Browser:  http://localhost:8080/apartment/
   (Stop with the red square button.)

=== B) BUILD THE WAR FILE ===
1. Maven panel (right side) > apartment > Lifecycle > double-click "package"
   (or terminal:  mvn clean package)
2. WAR is created at  target/apartment.war

=== C) RUN THE WAR IN TOMCAT ===
1. Download Apache Tomcat 10.1.x (NOT Tomcat 9).
2. Copy target/apartment.war into <Tomcat>/webapps/
3. Run <Tomcat>/bin/startup.bat (Windows) or startup.sh
4. Browser:  http://localhost:8080/apartment/

MANAGER LOGIN:  MGR001 / manager123
Residents register with the "Register here" link.

DATABASE: H2 in-memory by default (resets on restart). For MySQL edit the 3 lines
at the top of src/main/java/com/apt/DBUtil.java.
