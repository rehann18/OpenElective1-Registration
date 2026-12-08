<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>My Registration</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f6f9; margin: 0; padding: 40px; }
        .card { max-width: 600px; margin: auto; background: white; padding: 35px; border-radius: 8px; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        h1 { color: #2c3e50; margin-top: 0; }
        .info-row { display: flex; justify-content: space-between; padding: 12px 0; border-bottom: 1px solid #eee; }
        .label { font-weight: bold; color: #555; }
        .value { color: #222; }
        .btn-cancel { padding: 10px 20px; font-size: 15px; color: white; background-color: #e74c3c; border: none; border-radius: 4px; cursor: pointer; margin-top: 25px; }
        .btn-cancel:hover { background-color: #c0392b; }
        .empty-msg { color: #7f8c8d; font-size: 16px; margin: 25px 0; }
        .success { color: #27ae60; background: #e8f8f0; padding: 10px; border-radius: 4px; margin-bottom: 15px; }
        .back-link { display: inline-block; margin-bottom: 15px; color: #7f8c8d; text-decoration: none; }
        .btn-browse { display: inline-block; padding: 8px 16px; background-color: #3498db; color: white; text-decoration: none; border-radius: 4px; }
    </style>
</head>
<body>
    <div class="card">
        <a href="${pageContext.request.contextPath}/student/dashboard" class="back-link">← Back to Dashboard</a>
        <h1>MY REGISTRATION</h1>

        <c:if test="${param.cancelled == 'true'}">
            <div class="success">Registration cancelled successfully. Your seat has been released.</div>
        </c:if>

        <c:choose>
            <c:when test="${not empty registration}">
                <div class="info-row"><span class="label">Course Code:</span> <span class="value">${registration.courseCode}</span></div>
                <div class="info-row"><span class="label">Course Name:</span> <span class="value">${registration.courseName}</span></div>
                <div class="info-row"><span class="label">Faculty:</span> <span class="value">${registration.facultyName}</span></div>
                <div class="info-row"><span class="label">Credits:</span> <span class="value">${registration.credits}</span></div>
                <div class="info-row"><span class="label">Registration Date:</span> <span class="value">${registration.registrationDate}</span></div>

                <form action="${pageContext.request.contextPath}/student/cancel-registration" method="post" onsubmit="return confirm('Are you sure you want to cancel this course registration?');">
                    <input type="hidden" name="registrationId" value="${registration.registrationId}" />
                    <input type="hidden" name="courseId" value="${registration.courseId}" />
                    <button type="submit" class="btn-cancel">Cancel Registration</button>
                </form>
            </c:when>
            <c:otherwise>
                <p class="empty-msg">You have not registered for any Open Elective course yet.</p>
                <a href="${pageContext.request.contextPath}/student/courses" class="btn-browse">Browse Available Courses</a>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>