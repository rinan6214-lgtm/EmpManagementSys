# Java Enterprise Employee Management Portal

A full-stack, MVC-compliant web application designed for the Advanced Java Project (Assignment 10). This system provides secure, role-based access control, comprehensive CRUD capabilities, automated SMTP email dispatch, and dynamic table views.

![](https://ik.imagekit.io/arjmr0axl/1000125227.jpg)
![](https://ik.imagekit.io/arjmr0axl/1000125228.jpg)
![](https://ik.imagekit.io/arjmr0axl/1000125229.jpg)
## 🛠️ Technologies Used
* **Core Language:** Java EE (JSP & Servlets)
* **Database Management:** MySQL 8.0+
* **Application Server:** Apache Tomcat 9.0+
* **Dependencies:** JDBC (`mysql-connector-java`), JavaMail API (`javax.mail`, `activation`)
* **Design Pattern:** Model-View-Controller (MVC)
* **Development Environment:** Eclipse IDE, DBeaver, XAMPP

---

## 🚀 Quick Start Guide (Deployment)
If you just want to run and test the application without compiling the code, use the pre-packaged WAR file.

1. Go to the **[Releases](../../releases)** page of this repository.
2. Download the compiled `EmployeeManagementSystem.war` binary.
3. Drop the `.war` file directly into your Tomcat **`webapps`** directory (e.g., `C:\xampp\tomcat\webapps`).
4. Start your Tomcat service. The server will automatically unpack the application.
5. Visit the login portal in your browser: `http://localhost:8080/EmployeeManagementSystem/login.jsp` *(Adjust the port number if necessary).*
