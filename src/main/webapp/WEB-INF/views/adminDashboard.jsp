<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f6f9; margin: 0; padding: 40px; }
        .header { background: white; padding: 20px; border-radius: 6px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); margin-bottom: 30px; }
        h1 { color: #2c3e50; margin: 0 0 10px 0; }
        .nav-links a { display: inline-block; margin-right: 15px; padding: 10px 18px; text-decoration: none; border-radius: 4px; color: white; background-color: #2c3e50; }
        .nav-links a.logout { background-color: #e74c3c; }
        .nav-links a:hover { opacity: 0.9; }
    </style>
</head>
<body>
    <div class="header">
        <h1>ADMIN DASHBOARD</h1>
        <p>Welcome, Administrator (<strong>${username}</strong>)!</p>
        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/admin/add-course">Add Course</a>
            <a href="${pageContext.request.contextPath}/admin/courses">View Courses</a>
            <a href="${pageContext.request.contextPath}/admin/students">Registered Students</a>
            <a href="${pageContext.request.contextPath}/logout" class="logout">Logout</a>
        </div>
    </div>
</body>
</html>