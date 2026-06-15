<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    // Prevent unauthenticated access
    if (session.getAttribute("user") == null || !"Employee".equals(session.getAttribute("role"))) {
        response.sendRedirect("login.jsp?error=Unauthorized Access");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Employee Profile</title>
</head>
<body style="font-family: Arial, sans-serif; padding: 20px;">
    <h2>Employee Portal</h2>
    <h3>Welcome to your profile, <%= session.getAttribute("user") %>!</h3>
    <p>Here you can view your personal details and schedule.</p>
    
    <hr>
    <a href="login.jsp">Logout</a>
</body>
</html>