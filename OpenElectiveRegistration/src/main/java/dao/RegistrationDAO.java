package com.oe.registration.dao;

import com.oe.registration.model.StudentRegistrationView;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class RegistrationDAO {

    private final JdbcTemplate jdbcTemplate;

    public RegistrationDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static class RegistrationViewMapper implements RowMapper<StudentRegistrationView> {
        @Override
        public StudentRegistrationView mapRow(ResultSet rs, int rowNum) throws SQLException {
            StudentRegistrationView view = new StudentRegistrationView();
            view.setRegistrationId(rs.getInt("registration_id"));
            view.setStudentId(rs.getInt("student_id"));
            view.setUsername(rs.getString("username"));
            view.setCourseId(rs.getInt("course_id"));
            view.setCourseCode(rs.getString("course_code"));
            view.setCourseName(rs.getString("course_name"));
            view.setFacultyName(rs.getString("faculty_name"));
            view.setCredits(rs.getInt("credits"));
            view.setRegistrationDate(rs.getTimestamp("registration_date"));
            return view;
        }
    }

    public StudentRegistrationView findByStudentId(int studentId) {
        String sql = "SELECT r.registration_id, r.student_id, u.username, r.course_id, " +
                "c.course_code, c.course_name, c.faculty_name, c.credits, r.registration_date " +
                "FROM registrations r " +
                "JOIN users u ON r.student_id = u.user_id " +
                "JOIN courses c ON r.course_id = c.course_id " +
                "WHERE r.student_id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, new RegistrationViewMapper(), studentId);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public List<StudentRegistrationView> findAllRegistrations() {
        String sql = "SELECT r.registration_id, r.student_id, u.username, r.course_id, " +
                "c.course_code, c.course_name, c.faculty_name, c.credits, r.registration_date " +
                "FROM registrations r " +
                "JOIN users u ON r.student_id = u.user_id " +
                "JOIN courses c ON r.course_id = c.course_id " +
                "ORDER BY r.registration_date DESC";
        return jdbcTemplate.query(sql, new RegistrationViewMapper());
    }

    public int insertRegistration(int studentId, int courseId) {
        String sql = "INSERT INTO registrations (student_id, course_id) VALUES (?, ?)";
        return jdbcTemplate.update(sql, studentId, courseId);
    }

    public int deleteByRegistrationId(int registrationId) {
        String sql = "DELETE FROM registrations WHERE registration_id = ?";
        return jdbcTemplate.update(sql, registrationId);
    }

    public int countRegistrationsByCourseId(int courseId) {
        String sql = "SELECT COUNT(*) FROM registrations WHERE course_id = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, courseId);
        return count != null ? count : 0;
    }
}