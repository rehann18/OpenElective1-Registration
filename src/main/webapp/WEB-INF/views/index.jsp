<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Open Elective-I Registration</title>
    <style>
        body { font-family: Arial, sans-serif; text-align: center; margin-top: 80px; background-color: #f4f6f9; }
        .card { background: white; padding: 40px; border-radius: 8px; box-shadow: 0 4px 10px rgba(0,0,0,0.1); display: inline-block; }
        h1 { color: #2c3e50; }
        p { color: #7f8c8d; font-size: 18px; }
        .btn { display: inline-block; padding: 10px 24px; font-size: 16px; color: white; background-color: #3498db; border: none; border-radius: 4px; text-decoration: none; margin-top: 20px; }
        .btn:hover { background-color: #2980b9; }
    </style>
</head>
<body>
    <div class="card">
        <h1>Open Elective-I Course Registration System</h1>
        <p>Welcome to the Academic Course Registration Portal</p>
        <a href="${pageContext.request.contextPath}/login" class="btn">Proceed to Login</a>
    </div>
</body>
</html>