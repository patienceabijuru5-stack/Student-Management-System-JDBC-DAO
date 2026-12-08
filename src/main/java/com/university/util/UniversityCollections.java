package com.university.util;

import com.university.model.*;
import java.util.*;

public class UniversityCollections {
    private final List<Student> students = new ArrayList<>();
    private final Set<Integer> enrolledStudentIds = new HashSet<>();
    private final Map<Integer, List<Course>> courseRosters = new HashMap<>();

    public void addStudent(Student student) { students.add(student); }
    public void markEnrolled(int studentId) { enrolledStudentIds.add(studentId); }
    public void addCourseToRoster(int studentId, Course course) {
        courseRosters.computeIfAbsent(studentId, key -> new ArrayList<>()).add(course);
    }
    public void printSummary() {
        System.out.println("List: " + students.size() + " student(s)");
        System.out.println("Set: " + enrolledStudentIds.size() + " unique enrolled student ID(s)");
        System.out.println("Map: " + courseRosters.size() + " student course roster(s)");
    }
}
