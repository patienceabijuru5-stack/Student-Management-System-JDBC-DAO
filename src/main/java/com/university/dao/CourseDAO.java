package com.university.dao;

import com.university.database.DatabaseConnection;
import com.university.model.Course;
import java.sql.*;
import java.util.*;

public class CourseDAO {
    public int insert(Course course) throws SQLException {
        String sql = "INSERT INTO courses(course_code,course_name,credits,instructor_id) VALUES(?,?,?,?) RETURNING course_id";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, course.getCode()); p.setString(2, course.getName()); p.setInt(3, course.getCredits());
            if (course.getInstructorId() == null) p.setNull(4, Types.INTEGER);
            else p.setInt(4, course.getInstructorId());
            try (ResultSet r = p.executeQuery()) { r.next(); return r.getInt(1); }
        }
    }
    public List<Course> findAll() throws SQLException {
        List<Course> list = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement("SELECT * FROM courses ORDER BY course_id");
             ResultSet r = p.executeQuery()) {
            while (r.next()) {
                int raw = r.getInt("instructor_id");
                Integer instructorId = r.wasNull() ? null : raw;
                list.add(new Course(r.getInt("course_id"), r.getString("course_code"),
                        r.getString("course_name"), r.getInt("credits"), instructorId));
            }
        }
        return list;
    }
    public boolean delete(int id) throws SQLException {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement("DELETE FROM courses WHERE course_id=?")) {
            p.setInt(1, id); return p.executeUpdate() > 0;
        }
    }
}
