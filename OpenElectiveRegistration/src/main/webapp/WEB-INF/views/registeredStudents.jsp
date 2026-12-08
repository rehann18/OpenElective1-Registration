<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registered Students - Admin</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f6f9; margin: 0; padding: 40px; }
        .container { max-width: 950px; margin: auto; background: white; padding: 30px; border-radius: 8px; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        h1 { color: #2c3e50; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { padding: 12px 14px; border-bottom: 1px solid #ddd; text-align: left; }
        th { background-color: #f8f9fa; color: #333; }
        .back-link { display: inline-block; margin-bottom: 15px; color: #7f8c8d; text-decoration: none; }
        .empty-msg { color: #7f8c8d; padding: 20px 0; font-style: italic; }
    </style>
</head>
<body>
    <div class="container">
        <a href="${pageContext.request.contextPath}/admin/dashboard" class="back-link">← Back to Dashboard</a>
        <h1>Registered Students Roster</h1>

        <c:choose>
            <c:when test="${not empty registrations}">
                <table>
                    <thead>
                        <tr>
                            <th>Student Username</th>
                            <th>Course Code</th>
                            <th>Course Name</th>
                            <th>Faculty</th>
                            <th>Registration Date</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${registrations}" var="r">
                            <tr>
                                <td><strong>${r.username}</strong></td>
                                <td>${r.courseCode}</td>
                                <td>${r.courseName}</td>
                                <td>${r.facultyName}</td>
                                <td>${r.registrationDate}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:when>
            <c:otherwise>
                <div class="empty-msg">No students have registered for any Open Elective courses yet.</div>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>