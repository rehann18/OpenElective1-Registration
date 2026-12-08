package com.oe.registration.service;

import com.oe.registration.dao.CourseDAO;
import com.oe.registration.dao.RegistrationDAO;
import com.oe.registration.model.Course;
import com.oe.registration.model.StudentRegistrationView;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RegistrationService {

    private final RegistrationDAO registrationDAO;
    private final CourseDAO courseDAO;

    public RegistrationService(RegistrationDAO registrationDAO, CourseDAO courseDAO) {
        this.registrationDAO = registrationDAO;
        this.courseDAO = courseDAO;
    }

    public StudentRegistrationView getRegistrationForStudent(int studentId) {
        return registrationDAO.findByStudentId(studentId);
    }

    public List<StudentRegistrationView> getAllRegistrations() {
        return registrationDAO.findAllRegistrations();
    }

    public int getRegistrationCountForCourse(int courseId) {
        return registrationDAO.countRegistrationsByCourseId(courseId);
    }

    /**
     * Database Transaction:
     * 1. Validate student is not already registered.
     * 2. Validate course has available seats.
     * 3. Insert registration record.
     * 4. Decrement available seats.
     * Rollbacks automatically if any runtime exception occurs.
     */
    @Transactional(rollbackFor = Exception.class)
    public String registerCourse(int studentId, int courseId) {
        StudentRegistrationView existing = registrationDAO.findByStudentId(studentId);
        if (existing != null) {
            return "You have already registered for an Open Elective course: " + existing.getCourseCode();
        }

        Course course = courseDAO.findById(courseId);
        if (course == null) {
            return "Course not found.";
        }

        if (course.getAvailableSeats() <= 0) {
            return "Registration Full";
        }

        int rowsUpdated = courseDAO.decrementAvailableSeats(courseId);
        if (rowsUpdated == 0) {
            return "Registration Full";
        }

        registrationDAO.insertRegistration(studentId, courseId);
        return "SUCCESS";
    }

    /**
     * Cancellation Transaction:
     * 1. Delete registration record.
     * 2. Increment available seats.
     */
    @Transactional(rollbackFor = Exception.class)
    public boolean cancelRegistration(int studentId, int registrationId, int courseId) {
        int rowsDeleted = registrationDAO.deleteByRegistrationId(registrationId);
        if (rowsDeleted > 0) {
            courseDAO.incrementAvailableSeats(courseId);
            return true;
        }
        return false;
    }
}