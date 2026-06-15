package com.ems.servlet;

import com.ems.dao.EmployeeDAO;
import java.io.IOException;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/LoadEmployeeServlet")
public class LoadEmployeeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        
        EmployeeDAO dao = new EmployeeDAO();
        Map<String, Object> employee = dao.getEmployeeById(id);
        
        if (employee != null) {
            request.setAttribute("employee", employee);
            request.getRequestDispatcher("editEmployee.jsp").forward(request, response);
        } else {
            request.getSession().setAttribute("errorMsg", "Employee not found.");
            response.sendRedirect("AdminDashboardServlet");
        }
    }
}