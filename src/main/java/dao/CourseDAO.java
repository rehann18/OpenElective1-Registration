package com.oe.registration.dao;

import com.oe.registration.model.Course;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class CourseDAO {

    private final JdbcTemplate jdbcTemplate;

    public CourseDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static class CourseRowMapper implements RowMapper<Course> {
        @Override
        public Course mapRow(ResultSet rs, int rowNum) throws SQLException {
            Course c = new Course();
            c.setCourseId(rs.getInt("course_id"));
            c.setCourseCode(rs.getString("course_code"));
            c.setCourseName(rs.getString("course_name"));
            c.setFacultyName(rs.getString("faculty_name"));
            c.setCredits(rs.getInt("credits"));
            c.setTotalSeats(rs.getInt("total_seats"));
            c.setAvailableSeats(rs.getInt("available_seats"));
            c.setSemester(rs.getString("semester"));
            c.setDepartment(rs.getString("department"));
            return c;
        }
    }

    public List<Course> findAll() {
        String sql = "SELECT * FROM courses ORDER BY course_code ASC";
        return jdbcTemplate.query(sql, new CourseRowMapper());
    }

    public Course findById(int courseId) {
        String sql = "SELECT * FROM courses WHERE course_id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, new CourseRowMapper(), courseId);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public int decrementAvailableSeats(int courseId) {
        String sql = "UPDATE courses SET available_seats = available_seats - 1 WHERE course_id = ? AND available_seats > 0";
        return jdbcTemplate.update(sql, courseId);
    }

    public int incrementAvailableSeats(int courseId) {
        String sql = "UPDATE courses SET available_seats = available_seats + 1 WHERE course_id = ? AND available_seats < total_seats";
        return jdbcTemplate.update(sql, courseId);
    }

    public int save(Course c) {
        String sql = "INSERT INTO courses (course_code, course_name, faculty_name, credits, total_seats, available_seats, semester, department) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql, c.getCourseCode(), c.getCourseName(), c.getFacultyName(),
                c.getCredits(), c.getTotalSeats(), c.getTotalSeats(), c.getSemester(), c.getDepartment());
    }

    public int update(Course c) {
        String sql = "UPDATE courses SET course_name = ?, faculty_name = ?, credits = ?, total_seats = ?, semester = ?, department = ? WHERE course_id = ?";
        return jdbcTemplate.update(sql, c.getCourseName(), c.getFacultyName(), c.getCredits(),
                c.getTotalSeats(), c.getSemester(), c.getDepartment(), c.getCourseId());
    }

    public int delete(int courseId) {
        String sql = "DELETE FROM courses WHERE course_id = ?";
        return jdbcTemplate.update(sql, courseId);
    }
}