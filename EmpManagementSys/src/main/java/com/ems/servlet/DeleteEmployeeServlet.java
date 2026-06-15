package com.ems.servlet;

import com.ems.dao.EmployeeDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/DeleteEmployeeServlet")
public class DeleteEmployeeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        
        EmployeeDAO dao = new EmployeeDAO();
        if (dao.deleteEmployee(id)) {
            request.getSession().setAttribute("successMsg", "Employee successfully deleted.");
        } else {
            request.getSession().setAttribute("errorMsg", "Failed to delete employee.");
        }
        
        response.sendRedirect("AdminDashboardServlet");
    }
}