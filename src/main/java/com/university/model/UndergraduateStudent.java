package com.university.model;

public class UndergraduateStudent extends Student {
    public UndergraduateStudent(int id, String name, String email, double gpa) {
        super(id, name, email, gpa);
    }
    @Override public double calculateGPA() { return getBaseGpa(); }
    @Override public String getStudentType() { return "UNDERGRADUATE"; }
}
