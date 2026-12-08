<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registration Successful</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f6f9; text-align: center; padding-top: 80px; }
        .box { background: white; padding: 40px; border-radius: 8px; box-shadow: 0 4px 10px rgba(0,0,0,0.1); display: inline-block; }
        h1 { color: #27ae60; }
        .btn { display: inline-block; padding: 10px 20px; background-color: #3498db; color: white; text-decoration: none; border-radius: 4px; margin: 10px; }
    </style>
</head>
<body>
    <div class="box">
        <h1>REGISTRATION SUCCESSFUL</h1>
        <p>${successMessage}</p>
        <a href="${pageContext.request.contextPath}/student/my-registration" class="btn">View My Registration</a>
        <a href="${pageContext.request.contextPath}/student/dashboard" class="btn">Back to Dashboard</a>
    </div>
</body>
</html>