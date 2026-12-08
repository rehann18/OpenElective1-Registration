package com.oe.registration.service;

import com.oe.registration.dao.CourseDAO;
import com.oe.registration.model.Course;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseDAO courseDAO;

    public CourseService(CourseDAO courseDAO) {
        this.courseDAO = courseDAO;
    }

    public List<Course> getAllCourses() {
        return courseDAO.findAll();
    }

    public Course getCourseById(int courseId) {
        return courseDAO.findById(courseId);
    }

    public boolean addCourse(Course course) {
        return courseDAO.save(course) > 0;
    }

    public boolean updateCourse(Course course) {
        return courseDAO.update(course) > 0;
    }

    public boolean deleteCourse(int courseId) {
        return courseDAO.delete(courseId) > 0;
    }
}