package com.ems.servlet;

import com.ems.dao.EmployeeDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/UpdateEmployeeServlet")
public class UpdateEmployeeServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String dept = request.getParameter("department");
        double salary = Double.parseDouble(request.getParameter("salary"));
        String email = request.getParameter("email");

        EmployeeDAO dao = new EmployeeDAO();
        if (dao.updateEmployee(id, name, dept, salary, email)) {
            request.getSession().setAttribute("successMsg", "Employee record updated successfully.");
        } else {
            request.getSession().setAttribute("errorMsg", "Failed to update employee.");
        }
        
        response.sendRedirect("AdminDashboardServlet");
    }
}