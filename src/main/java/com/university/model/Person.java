package com.university.model;

public abstract class Person {
    private int id;
    private String fullName;
    private String email;

    protected Person(int id, String fullName, String email) {
        this.id = id;
        setFullName(fullName);
        setEmail(email);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank()) throw new IllegalArgumentException("Name is required.");
        this.fullName = fullName.trim();
    }
    public String getEmail() { return email; }
    public void setEmail(String email) {
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"))
            throw new IllegalArgumentException("Enter a valid email.");
        this.email = email.trim();
    }

    @Override
    public String toString() {
        return "id=" + id + ", name='" + fullName + "', email='" + email + "'";
    }
}
