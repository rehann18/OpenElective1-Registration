<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Update Course</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f6f9; margin: 0; padding: 40px; }
        .card { max-width: 550px; margin: auto; background: white; padding: 30px; border-radius: 8px; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        h1 { color: #2c3e50; margin-top: 0; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; color: #444; font-size: 14px; }
        input[type="text"], input[type="number"] { width: 100%; padding: 9px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; }
        input[readonly] { background-color: #f1f2f6; cursor: not-allowed; }
        .btn { padding: 10px 20px; background-color: #f39c12; color: white; border: none; border-radius: 4px; font-size: 16px; cursor: pointer; }
        .btn:hover { background-color: #d68910; }
        .error { color: #e74c3c; background: #fdeaea; padding: 10px; border-radius: 4px; margin-bottom: 15px; }
        .back-link { display: inline-block; margin-bottom: 15px; color: #7f8c8d; text-decoration: none; }
    </style>
</head>
<body>
    <div class="card">
        <a href="${pageContext.request.contextPath}/admin/courses" class="back-link">← Back to Course Catalog</a>
        <h1>Update Course</h1>

        <c:if test="${not empty error}">
            <div class="error">${error}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/admin/update-course" method="post">
            <input type="hidden" name="courseId" value="${course.courseId}" />

            <div class="form-group">
                <label>Course Code (Non-editable)</label>
                <input type="text" name="courseCode" value="${course.courseCode}" readonly />
            </div>
            <div class="form-group">
                <label>Course Name</label>
                <input type="text" name="courseName" value="${course.courseName}" required />
            </div>
            <div class="form-group">
                <label>Faculty Name</label>
                <input type="text" name="facultyName" value="${course.facultyName}" required />
            </div>
            <div class="form-group">
                <label>Credits</label>
                <input type="number" name="credits" value="${course.credits}" min="1" max="5" required />
            </div>
            <div class="form-group">
                <label>Total Seats</label>
                <input type="number" name="totalSeats" value="${course.totalSeats}" min="1" max="120" required />
            </div>
            <div class="form-group">
                <label>Semester</label>
                <input type="text" name="semester" value="${course.semester}" required />
            </div>
            <div class="form-group">
                <label>Department</label>
                <input type="text" name="department" value="${course.department}" required />
            </div>
            <button type="submit" class="btn">Update Course</button>
        </form>
    </div>
</body>
</html>