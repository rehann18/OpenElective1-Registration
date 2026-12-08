<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Course Details</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f6f9; margin: 0; padding: 40px; }
        .card { max-width: 600px; margin: auto; background: white; padding: 35px; border-radius: 8px; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        h1 { color: #2c3e50; margin-top: 0; }
        .info-row { display: flex; justify-content: space-between; padding: 10px 0; border-bottom: 1px solid #eee; }
        .label { font-weight: bold; color: #555; }
        .value { color: #222; }
        .btn { padding: 10px 20px; font-size: 16px; color: white; background-color: #27ae60; border: none; border-radius: 4px; cursor: pointer; margin-top: 20px; }
        .btn:hover { background-color: #219150; }
        .btn-disabled { background-color: #bdc3c7; cursor: not-allowed; }
        .error { color: #e74c3c; background: #fdeaea; padding: 12px; border-radius: 4px; margin-bottom: 20px; }
        .back-link { display: inline-block; margin-bottom: 15px; color: #7f8c8d; text-decoration: none; }
    </style>
</head>
<body>
    <div class="card">
        <a href="${pageContext.request.contextPath}/student/courses" class="back-link">← Back to Courses</a>
        <h1>COURSE DETAILS</h1>

        <c:if test="${not empty errorMessage}">
            <div class="error">${errorMessage}</div>
        </c:if>

        <div class="info-row"><span class="label">Course Code:</span> <span class="value">${course.courseCode}</span></div>
        <div class="info-row"><span class="label">Course Name:</span> <span class="value">${course.courseName}</span></div>
        <div class="info-row"><span class="label">Faculty:</span> <span class="value">${course.facultyName}</span></div>
        <div class="info-row"><span class="label">Credits:</span> <span class="value">${course.credits}</span></div>
        <div class="info-row"><span class="label">Total Seats:</span> <span class="value">${course.totalSeats}</span></div>
        <div class="info-row"><span class="label">Available Seats:</span> <span class="value">${course.availableSeats}</span></div>
        <div class="info-row"><span class="label">Semester:</span> <span class="value">${course.semester}</span></div>
        <div class="info-row"><span class="label">Department:</span> <span class="value">${course.department}</span></div>

        <form action="${pageContext.request.contextPath}/student/register" method="post">
            <input type="hidden" name="courseId" value="${course.courseId}" />
            <c:choose>
                <c:when test="${course.availableSeats > 0}">
                    <button type="submit" class="btn">Register</button>
                </c:when>
                <c:otherwise>
                    <button type="button" class="btn btn-disabled" disabled>Registration Full</button>
                </c:otherwise>
            </c:choose>
        </form>
    </div>
</body>
</html>