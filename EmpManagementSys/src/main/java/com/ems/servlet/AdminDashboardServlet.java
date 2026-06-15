package com.ems.servlet;

import com.ems.dao.EmployeeDAO;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/AdminDashboardServlet")
public class AdminDashboardServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int page = request.getParameter("page") != null ? Integer.parseInt(request.getParameter("page")) : 1;
        String sort = request.getParameter("sort") != null ? request.getParameter("sort") : "emp_id";
        
        EmployeeDAO dao = new EmployeeDAO();
        List<Map<String, Object>> employees = dao.getEmployees(page, 5, sort); // 5 records per page
        
        request.setAttribute("employees", employees);
        request.setAttribute("currentPage", page);
        request.setAttribute("currentSort", sort);
        request.getRequestDispatcher("adminDashboard.jsp").forward(request, response);
    }
}