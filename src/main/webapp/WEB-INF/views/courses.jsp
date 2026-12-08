<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Available Courses</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f6f9; margin: 0; padding: 40px; }
        .container { max-width: 900px; margin: auto; background: white; padding: 30px; border-radius: 8px; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        h1 { color: #2c3e50; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { padding: 12px 15px; border-bottom: 1px solid #ddd; text-align: left; }
        th { background-color: #f8f9fa; color: #333; }
        .badge { padding: 4px 8px; border-radius: 4px; font-weight: bold; }
        .badge-green { background-color: #e8f8f0; color: #27ae60; }
        .badge-red { background-color: #fdeaea; color: #e74c3c; }
        .btn { padding: 6px 14px; background-color: #3498db; color: white; border-radius: 4px; text-decoration: none; display: inline-block; }
        .btn:hover { background-color: #2980b9; }
        .back-link { display: inline-block; margin-bottom: 15px; color: #7f8c8d; text-decoration: none; }
    </style>
</head>
<body>
    <div class="container">
        <a href="${pageContext.request.contextPath}/student/dashboard" class="back-link">← Back to Dashboard</a>
        <h1>Available Open Elective-I Courses</h1>

        <table>
            <thead>
                <tr>
                    <th>Code</th>
                    <th>Course Name</th>
                    <th>Faculty</th>
                    <th>Credits</th>
                    <th>Available Seats</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${courses}" var="c">
                    <tr>
                        <td><strong>${c.courseCode}</strong></td>
                        <td>${c.courseName}</td>
                        <td>${c.facultyName}</td>
                        <td>${c.credits}</td>
                        <td>
                            <c:choose>
                                <c:when test="${c.availableSeats > 0}">
                                    <span class="badge badge-green">${c.availableSeats} / ${c.totalSeats}</span>
                                </c:when>
                                <c:otherwise>
                                    <span class="badge badge-red">Registration Full</span>
                                </c:otherwise>
                            </c:choose>
                        </td>
                        <td>
                            <a href="${pageContext.request.contextPath}/student/course-details?id=${c.courseId}" class="btn">View Details</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</body>
</html>