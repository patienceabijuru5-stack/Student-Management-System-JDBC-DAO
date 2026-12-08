package com.university.model;

public abstract class Student extends Person {
    private double baseGpa;

    protected Student(int id, String name, String email, double baseGpa) {
        super(id, name, email);
        setBaseGpa(baseGpa);
    }

    public double getBaseGpa() { return baseGpa; }
    public void setBaseGpa(double baseGpa) {
        if (baseGpa < 0 || baseGpa > 4) throw new IllegalArgumentException("GPA must be from 0.0 to 4.0.");
        this.baseGpa = baseGpa;
    }

    public abstract double calculateGPA();
    public abstract String getStudentType();

    @Override
    public String toString() {
        return "Student{" + super.toString() + ", type=" + getStudentType()
                + ", baseGpa=" + baseGpa + ", calculatedGpa=" + String.format("%.2f", calculateGPA()) + "}";
    }
}
