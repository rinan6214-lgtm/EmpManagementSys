<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%
    // Ensure the Servlet isn't bypassed
    List<Map<String, Object>> empList = (List<Map<String, Object>>) request.getAttribute("employees");
    if (empList == null) {
        response.sendRedirect("AdminDashboardServlet");
        return;
    }

    Integer currentPageAttr = (Integer) request.getAttribute("currentPage");
    int currentPage = (currentPageAttr != null) ? currentPageAttr : 1;
    
    String currentSort = (String) request.getAttribute("currentSort");
    if (currentSort == null) currentSort = "emp_id";
%>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        table { border-collapse: collapse; width: 90%; margin-top: 20px; }
        th, td { border: 1px solid #ddd; padding: 10px; text-align: left; }
        th { background-color: #007bff; }
        th a { color: white; text-decoration: none; }
        .pagination { margin-top: 15px; }
        .pagination a { padding: 5px 10px; border: 1px solid #ccc; text-decoration: none; margin-right: 5px; }
        .alert-success { background-color: #d4edda; color: #155724; padding: 15px; border: 1px solid #c3e6cb; margin-bottom: 20px; font-weight: bold; width: 90%; }
        .alert-error { background-color: #f8d7da; color: #721c24; padding: 15px; border: 1px solid #f5c6cb; margin-bottom: 20px; font-weight: bold; width: 90%; }
        .form-container { margin-bottom: 20px; padding: 15px; border: 1px solid #ccc; width: 90%; background-color: #f9f9f9; }
        .form-input { padding: 5px; margin-right: 10px; }
        .btn-submit { padding: 6px 15px; background-color: #28a745; color: white; border: none; cursor: pointer; }
    </style>
</head>
<body>
    <h2>Administrator Dashboard</h2>
    <p>Welcome, <%= session.getAttribute("user") %> | <a href="login.jsp">Logout</a></p>

    <%-- Banner Notification Area --%>
    <% 
        String successMsg = (String) session.getAttribute("successMsg");
        if (successMsg != null) { 
    %>
        <div class="alert-success"><%= successMsg %></div>
    <% 
            session.removeAttribute("successMsg"); // Clear to prevent showing on refresh
        } 
        
        String errorMsg = (String) session.getAttribute("errorMsg");
        if (errorMsg != null) {
    %>
        <div class="alert-error"><%= errorMsg %></div>
    <%
            session.removeAttribute("errorMsg");
        }
    %>

    <%-- Add Employee Form --%>
    <div class="form-container">
        <h3>Add New Employee</h3>
        <form action="AddEmployeeServlet" method="POST">
            <input type="text" name="name" placeholder="Full Name" required class="form-input">
            <input type="text" name="department" placeholder="Department" required class="form-input">
            <input type="number" name="salary" placeholder="Salary" required class="form-input">
            <input type="email" name="email" placeholder="Email Address" required class="form-input">
            <input type="submit" value="Add Employee" class="btn-submit">
        </form>
    </div>

    <%-- Employee Data Table --%>
    <table>
        <tr>
            <th><a href="AdminDashboardServlet?sort=name&page=<%= currentPage %>">Name</a></th>
            <th><a href="AdminDashboardServlet?sort=department&page=<%= currentPage %>">Department</a></th>
            <th><a href="AdminDashboardServlet?sort=salary&page=<%= currentPage %>">Salary</a></th>
            <th>Email</th>
            <th>Actions</th>
        </tr>
        <% 
            if (!empList.isEmpty()) {
                for (Map<String, Object> emp : empList) { 
        %>
        <tr>
            <td>₹<%= emp.get("salary") %></td>
            <td><%= emp.get("name") %></td>
            <td><%= emp.get("department") %></td>
            <td><%= emp.get("email") %></td>
            <td>
                <a href="LoadEmployeeServlet?id=<%= emp.get("id") %>" style="padding: 5px 10px; background: #ffc107; color: black; text-decoration: none; border-radius: 3px;">Edit</a> 
                <a href="DeleteEmployeeServlet?id=<%= emp.get("id") %>" onclick="return confirm('Are you sure you want to delete this employee?');" style="padding: 5px 10px; background: #dc3545; color: white; text-decoration: none; border-radius: 3px;">Delete</a>
            </td>
        </tr>
        <%      } 
            } else { 
        %>
        <tr><td colspan="5">No records found.</td></tr>
        <% } %>
    </table>

    <%-- Pagination Controls --%>
    <div class="pagination">
        <% if (currentPage > 1) { %>
            <a href="AdminDashboardServlet?page=<%= currentPage - 1 %>&sort=<%= currentSort %>">Previous</a>
        <% } %>
        <a href="AdminDashboardServlet?page=<%= currentPage + 1 %>&sort=<%= currentSort %>">Next</a>
    </div>
</body>
</html>