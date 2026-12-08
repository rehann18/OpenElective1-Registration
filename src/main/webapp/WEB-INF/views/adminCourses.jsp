<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Manage Courses - Admin</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f6f9; margin: 0; padding: 40px; }
        .container { max-width: 1050px; margin: auto; background: white; padding: 30px; border-radius: 8px; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        h1 { color: #2c3e50; }
        .header-actions { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
        .btn-add { padding: 9px 18px; background-color: #27ae60; color: white; border-radius: 4px; text-decoration: none; font-weight: bold; }
        table { width: 100%; border-collapse: collapse; margin-top: 10px; }
        th, td { padding: 12px 14px; border-bottom: 1px solid #ddd; text-align: left; }
        th { background-color: #f8f9fa; color: #333; }
        .btn-edit { padding: 6px 12px; background-color: #f39c12; color: white; text-decoration: none; border-radius: 3px; font-size: 13px; margin-right: 5px; }
        .btn-del { padding: 6px 12px; background-color: #e74c3c; color: white; border: none; border-radius: 3px; font-size: 13px; cursor: pointer; }
        .btn-del:hover { background-color: #c0392b; }
        .alert { padding: 12px; border-radius: 4px; margin-bottom: 15px; }
        .alert-success { background-color: #e8f8f0; color: #27ae60; }
        .alert-error { background-color: #fdeaea; color: #e74c3c; }
        .back-link { display: inline-block; margin-bottom: 15px; color: #7f8c8d; text-decoration: none; }
    </style>
</head>
<body>
    <div class="container">
        <a href="${pageContext.request.contextPath}/admin/dashboard" class="back-link">← Back to Dashboard</a>

        <div class="header-actions">
            <h1>Course Catalog Management</h1>
            <a href="${pageContext.request.contextPath}/admin/add-course" class="btn-add">+ Add New Course</a>
        </div>

        <c:if test="${param.added == 'true'}">
            <div class="alert alert-success">Course added successfully!</div>
        </c:if>
        <c:if test="${param.updated == 'true'}">
            <div class="alert alert-success">Course updated successfully!</div>
        </c:if>
        <c:if test="${param.deleted == 'true'}">
            <div class="alert alert-success">Course deleted successfully!</div>
        </c:if>
        <c:if test="${param.error == 'hasRegistrations'}">
            <div class="alert alert-error">Cannot delete course: Students are actively registered for it!</div>
        </c:if>

        <table>
            <thead>
                <tr>
                    <th>Code</th>
                    <th>Course Name</th>
                    <th>Faculty</th>
                    <th>Credits</th>
                    <th>Total Seats</th>
                    <th>Available Seats</th>
                    <th>Department</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${courses}" var="c">
                    <tr>
                        <td><strong>${c.courseCode}</strong></td>
                        <td>${c.courseName}</td>
                        <td>${c.facultyName}</td>
                        <td>${c.credits}</td>
                        <td>${c.totalSeats}</td>
                        <td>${c.availableSeats}</td>
                        <td>${c.department}</td>
                        <td style="white-space: nowrap;">
                            <a href="${pageContext.request.contextPath}/admin/update-course?id=${c.courseId}" class="btn-edit">Edit</a>
                            <form action="${pageContext.request.contextPath}/admin/delete-course" method="post" style="display:inline;" onsubmit="return confirm('Delete course ${c.courseCode}?');">
                                <input type="hidden" name="id" value="${c.courseId}" />
                                <button type="submit" class="btn-del">Delete</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</body>
</html>