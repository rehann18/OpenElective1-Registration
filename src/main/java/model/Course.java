package com.oe.registration.model;

public class Course {
    private int courseId;
    private String courseCode;
    private String courseName;
    private String facultyName;
    private int credits;
    private int totalSeats;
    private int availableSeats;
    private String semester;
    private String department;

    public Course() {}

    public Course(int courseId, String courseCode, String courseName, String facultyName,
                  int credits, int totalSeats, int availableSeats, String semester, String department) {
        this.courseId = courseId;
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.facultyName = facultyName;
        this.credits = credits;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
        this.semester = semester;
        this.department = department;
    }

    public int getCourseId() { return courseId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public String getFacultyName() { return facultyName; }
    public void setFacultyName(String facultyName) { this.facultyName = facultyName; }

    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }

    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }

    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }

    public String getSemester() { return semester; }
    public void setSemester(String semester) { this.semester = semester; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
}