Java Enterprise Employee Management Portal %HEADING%java-enterprise-employee-management-portal%HEADING%

A full-stack, MVC-compliant web application designed for the Advanced Java Project (Assignment 10). This system provides secure, role-based access control, comprehensive CRUD capabilities, automated SMTP email dispatch, and dynamic table views.

🛠️ Technologies Used %HEADING%️-technologies-used%HEADING%

Core Language: Java EE (JSP & Servlets)
Database Management: MySQL 8.0+
Application Server: Apache Tomcat 9.0+
Dependencies: JDBC ( mysql-connector-java ), JavaMail API ( javax.mail ,  activation )
Design Pattern: Model-View-Controller (MVC)
Development Environment: Eclipse IDE, DBeaver, XAMPP

 

🚀 Quick Start Guide (Deployment) %HEADING%-quick-start-guide-deployment%HEADING%

If you just want to run and test the application without compiling the code, use the pre-packaged WAR file.

Go to the Releases page of this repository.
Download the compiled  EmployeeManagementSystem.war  binary.
Drop the  .war  file directly into your Tomcat  webapps  directory (e.g.,  C:\xampp\tomcat\webapps ).
Start your Tomcat service. The server will automatically unpack the application.
Visit the login portal in your browser:  http://localhost:8080/EmployeeManagementSystem/login.jsp  (Adjust the port number if necessary).
