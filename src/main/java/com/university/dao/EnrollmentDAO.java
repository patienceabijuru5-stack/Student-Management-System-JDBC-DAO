package com.university.dao;

import com.university.database.DatabaseConnection;
import java.sql.*;
import java.util.*;

public class EnrollmentDAO {
    public boolean enroll(int studentId, int courseId) throws SQLException {
        String sql = "INSERT INTO enrollments(student_id,course_id) VALUES(?,?) ON CONFLICT(student_id,course_id) DO NOTHING";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, studentId); p.setInt(2, courseId); return p.executeUpdate() > 0;
        }
    }
    public boolean remove(int studentId, int courseId) throws SQLException {
        String sql = "DELETE FROM enrollments WHERE student_id=? AND course_id=?";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, studentId); p.setInt(2, courseId); return p.executeUpdate() > 0;
        }
    }
    public List<String> findCoursesForStudent(int studentId) throws SQLException {
        String sql = "SELECT c.course_code,c.course_name,c.credits FROM enrollments e "
                + "JOIN courses c ON e.course_id=c.course_id WHERE e.student_id=? ORDER BY c.course_code";
        List<String> list = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, studentId);
            try (ResultSet r = p.executeQuery()) {
                while (r.next()) list.add(r.getString(1) + " - " + r.getString(2) + " (" + r.getInt(3) + " credits)");
            }
        }
        return list;
    }
}
