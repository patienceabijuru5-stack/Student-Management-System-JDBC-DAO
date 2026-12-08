package com.university.model;

public class Course {
    private int id;
    private String code;
    private String name;
    private int credits;
    private Integer instructorId;

    public Course(int id, String code, String name, int credits, Integer instructorId) {
        this.id = id; setCode(code); setName(name); setCredits(credits); this.instructorId = instructorId;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getCode() { return code; }
    public void setCode(String code) {
        if (code == null || code.isBlank()) throw new IllegalArgumentException("Course code is required.");
        this.code = code.trim().toUpperCase();
    }
    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Course name is required.");
        this.name = name.trim();
    }
    public int getCredits() { return credits; }
    public void setCredits(int credits) {
        if (credits <= 0) throw new IllegalArgumentException("Credits must be positive.");
        this.credits = credits;
    }
    public Integer getInstructorId() { return instructorId; }
    public void setInstructorId(Integer instructorId) { this.instructorId = instructorId; }

    @Override public String toString() {
        return "Course{id=" + id + ", code='" + code + "', name='" + name
                + "', credits=" + credits + ", instructorId=" + instructorId + "}";
    }
}
