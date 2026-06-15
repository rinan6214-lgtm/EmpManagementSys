<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.Map" %>
<%
    Map<String, Object> emp = (Map<String, Object>) request.getAttribute("employee");
    if (emp == null) {
        response.sendRedirect("AdminDashboardServlet");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Employee</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 20px; }
        .form-container { width: 300px; padding: 20px; border: 1px solid #ccc; background: #f9f9f9; }
        input { width: 100%; margin-bottom: 10px; padding: 5px; }
        .btn { padding: 8px 15px; background: #007bff; color: white; border: none; cursor: pointer; }
        .btn-cancel { background: #dc3545; text-decoration: none; padding: 8px 15px; color: white; }
    </style>
</head>
<body>
    <h2>Edit Employee Record</h2>
    <div class="form-container">
        <form action="UpdateEmployeeServlet" method="POST">
            <input type="hidden" name="id" value="<%= emp.get("id") %>">
            
            <label>Name:</label>
            <input type="text" name="name" value="<%= emp.get("name") %>" required>
            
            <label>Department:</label>
            <input type="text" name="department" value="<%= emp.get("department") %>" required>
            
            <label>Salary:</label>
            <input type="number" step="0.01" name="salary" value="<%= emp.get("salary") %>" required>
            
            <label>Email:</label>
            <input type="email" name="email" value="<%= emp.get("email") %>" required>
            
            <button type="submit" class="btn">Save Changes</button>
            <a href="AdminDashboardServlet" class="btn-cancel">Cancel</a>
        </form>
    </div>
</body>
</html>