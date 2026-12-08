package com.university.model;

public class Instructor extends Person {
    private String department;

    public Instructor(int id, String name, String email, String department) {
        super(id, name, email); setDepartment(department);
    }
    public String getDepartment() { return department; }
    public void setDepartment(String department) {
        if (department == null || department.isBlank()) throw new IllegalArgumentException("Department is required.");
        this.department = department.trim();
    }
    @Override public String toString() {
        return "Instructor{" + super.toString() + ", department='" + department + "'}";
    }
}
