package com.ems.servlet;

import com.ems.dao.EmployeeDAO;
import com.ems.util.EmailUtility;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/AddEmployeeServlet")
public class AddEmployeeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        String dept = request.getParameter("department");
        double salary = Double.parseDouble(request.getParameter("salary"));
        String email = request.getParameter("email");

        EmployeeDAO dao = new EmployeeDAO();
        boolean isAdded = dao.addEmployee(name, dept, salary, email);

        HttpSession session = request.getSession();

        if (isAdded) {
            String subject = "Welcome to the Company!";
            String message = "Hello " + name + ",\n\nYour employee record has been successfully created in the system.\n"
                           + "Department: " + dept + "\nSalary: $" + salary;
            
            // Dispatches the email via your Gmail app password setup
            EmailUtility.sendEmail(email, subject, message);
            
            // Set the success message for the dashboard
            session.setAttribute("successMsg", "Success: Employee added and welcome email dispatched to " + email);
        } else {
            // Set an error message if the database insert fails
            session.setAttribute("errorMsg", "Error: Failed to add employee to the database. Email may already exist.");
        }

        response.sendRedirect("AdminDashboardServlet");
    }
}