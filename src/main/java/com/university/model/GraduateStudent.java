package com.university.model;

public class GraduateStudent extends Student {
    public GraduateStudent(int id, String name, String email, double gpa) {
        super(id, name, email, gpa);
    }
    // Demonstration-only rule to show polymorphism.
    @Override public double calculateGPA() { return Math.min(4.0, getBaseGpa() * 1.05); }
    @Override public String getStudentType() { return "GRADUATE"; }
}
