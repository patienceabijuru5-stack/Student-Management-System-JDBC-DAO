package com.university.dao;

import com.university.database.DatabaseConnection;
import com.university.model.*;
import java.sql.*;
import java.util.*;

public class StudentDAO {
    public int insert(Student s) throws SQLException {
        String sql = "INSERT INTO students(full_name,email,student_type,base_gpa) VALUES(?,?,?,?) RETURNING student_id";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, s.getFullName()); p.setString(2, s.getEmail());
            p.setString(3, s.getStudentType()); p.setDouble(4, s.getBaseGpa());
            try (ResultSet r = p.executeQuery()) { r.next(); return r.getInt(1); }
        }
    }
    public List<Student> findAll() throws SQLException {
        List<Student> list = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement("SELECT * FROM students ORDER BY student_id");
             ResultSet r = p.executeQuery()) {
            while (r.next()) list.add(map(r));
        }
        return list;
    }
    public Optional<Student> findById(int id) throws SQLException {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement("SELECT * FROM students WHERE student_id=?")) {
            p.setInt(1, id);
            try (ResultSet r = p.executeQuery()) { return r.next() ? Optional.of(map(r)) : Optional.empty(); }
        }
    }
    public boolean update(int id, String name, String email, double gpa) throws SQLException {
        String sql = "UPDATE students SET full_name=?, email=?, base_gpa=? WHERE student_id=?";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, name); p.setString(2, email); p.setDouble(3, gpa); p.setInt(4, id);
            return p.executeUpdate() > 0;
        }
    }
    public boolean delete(int id) throws SQLException {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement("DELETE FROM students WHERE student_id=?")) {
            p.setInt(1, id); return p.executeUpdate() > 0;
        }
    }
    private Student map(ResultSet r) throws SQLException {
        int id = r.getInt("student_id"); String name = r.getString("full_name");
        String email = r.getString("email"); String type = r.getString("student_type");
        double gpa = r.getDouble("base_gpa");
        return "GRADUATE".equals(type) ? new GraduateStudent(id, name, email, gpa)
                : new UndergraduateStudent(id, name, email, gpa);
    }
}
