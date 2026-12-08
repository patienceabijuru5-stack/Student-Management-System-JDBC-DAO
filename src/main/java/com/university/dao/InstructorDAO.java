package com.university.dao;

import com.university.database.DatabaseConnection;
import com.university.model.Instructor;
import java.sql.*;
import java.util.*;

public class InstructorDAO {
    public int insert(Instructor i) throws SQLException {
        String sql = "INSERT INTO instructors(full_name,email,department) VALUES(?,?,?) RETURNING instructor_id";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, i.getFullName()); p.setString(2, i.getEmail()); p.setString(3, i.getDepartment());
            try (ResultSet r = p.executeQuery()) { r.next(); return r.getInt(1); }
        }
    }
    public List<Instructor> findAll() throws SQLException {
        List<Instructor> list = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement("SELECT * FROM instructors ORDER BY instructor_id");
             ResultSet r = p.executeQuery()) {
            while (r.next()) list.add(new Instructor(r.getInt("instructor_id"), r.getString("full_name"),
                    r.getString("email"), r.getString("department")));
        }
        return list;
    }
}
