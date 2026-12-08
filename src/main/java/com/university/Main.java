package com.university;

import com.university.dao.*;
import com.university.database.DatabaseConnection;
import com.university.model.*;
import com.university.util.UniversityCollections;
import java.sql.*;
import java.util.*;

public class Main {
    private static final Scanner in = new Scanner(System.in);
    private static final StudentDAO students = new StudentDAO();
    private static final CourseDAO courses = new CourseDAO();
    private static final InstructorDAO instructors = new InstructorDAO();
    private static final EnrollmentDAO enrollments = new EnrollmentDAO();

    public static void main(String[] args) {
        System.out.println("===== UNIVERSITY MANAGEMENT SYSTEM =====");
        try (Connection ignored = DatabaseConnection.getConnection()) {
            System.out.println("PostgreSQL connection successful.");
            menu();
        } catch (SQLException e) {
            System.out.println("Database connection failed. Check PostgreSQL and DatabaseConnection.java.");
            System.out.println("Details: " + e.getMessage());
        }
        System.out.println("Goodbye.");
    }

    private static void menu() {
        boolean running = true;
        while (running) {
            System.out.println("\n1 Register student | 2 List students | 3 Search student | 4 Update student");
            System.out.println("5 Delete student | 6 Add course | 7 List courses | 8 Enroll student");
            System.out.println("9 Remove enrollment | 10 View student's courses | 11 Add instructor");
            System.out.println("12 List instructors | 13 Collections demo | 0 Exit");
            int choice = readInt("Choose: ");
            try {
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> students.findAll().forEach(System.out::println);
                    case 3 -> searchStudent();
                    case 4 -> updateStudent();
                    case 5 -> System.out.println(students.delete(readInt("Student ID: ")) ? "Deleted." : "Not found.");
                    case 6 -> addCourse();
                    case 7 -> courses.findAll().forEach(System.out::println);
                    case 8 -> System.out.println(enrollments.enroll(readInt("Student ID: "), readInt("Course ID: "))
                            ? "Enrolled." : "Not enrolled; check IDs or duplicate enrollment.");
                    case 9 -> System.out.println(enrollments.remove(readInt("Student ID: "), readInt("Course ID: "))
                            ? "Enrollment removed." : "Enrollment not found.");
                    case 10 -> viewCourses();
                    case 11 -> addInstructor();
                    case 12 -> instructors.findAll().forEach(System.out::println);
                    case 13 -> collectionsDemo();
                    case 0 -> running = false;
                    default -> System.out.println("Choose a valid menu number.");
                }
            } catch (SQLException | IllegalArgumentException e) {
                System.out.println("Operation failed: " + e.getMessage());
            }
        }
    }

    private static void addStudent() throws SQLException {
        String name = readText("Full name: ");
        String email = readText("Email: ");
        String type;
        while (true) {
            type = readText("1 Undergraduate, 2 Graduate: ");
            if (type.equals("1") || type.equals("2")) break;
            System.out.println("Enter 1 or 2.");
        }
        double gpa = readGpa();
        Student s = type.equals("2") ? new GraduateStudent(0, name, email, gpa)
                : new UndergraduateStudent(0, name, email, gpa);
        System.out.println("Student saved with ID: " + students.insert(s));
        System.out.println(s);
    }

    private static void searchStudent() throws SQLException {
        Optional<Student> found = students.findById(readInt("Student ID: "));
        System.out.println(found.map(Object::toString).orElse("Student not found."));
    }

    private static void updateStudent() throws SQLException {
        int id = readInt("Student ID: ");
        String name = readText("New name: ");
        String email = readText("New email: ");
        double gpa = readGpa();
        System.out.println(students.update(id, name, email, gpa) ? "Updated." : "Student not found.");
    }

    private static void addCourse() throws SQLException {
        String code = readText("Course code: ");
        String name = readText("Course name: ");
        int credits = readInt("Credits: ");
        int instructorId = readInt("Instructor ID (0 for none): ");
        Course course = new Course(0, code, name, credits, instructorId == 0 ? null : instructorId);
        System.out.println("Course saved with ID: " + courses.insert(course));
    }

    private static void viewCourses() throws SQLException {
        int id = readInt("Student ID: ");
        List<String> list = enrollments.findCoursesForStudent(id);
        if (list.isEmpty()) System.out.println("No courses found for this student.");
        else list.forEach(System.out::println);
    }

    private static void addInstructor() throws SQLException {
        Instructor instructor = new Instructor(0, readText("Full name: "),
                readText("Email: "), readText("Department: "));
        System.out.println("Instructor saved with ID: " + instructors.insert(instructor));
    }

    private static void collectionsDemo() throws SQLException {
        UniversityCollections demo = new UniversityCollections();
        for (Student s : students.findAll()) {
            demo.addStudent(s);
            demo.markEnrolled(s.getId());
        }
        demo.printSummary();
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = in.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field is required.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(in.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a whole number."); }
        }
    }

    private static double readGpa() {
        while (true) {
            System.out.print("GPA (0.0 - 4.0): ");
            try {
                double gpa = Double.parseDouble(in.nextLine().trim());
                if (gpa >= 0 && gpa <= 4) return gpa;
                System.out.println("GPA must be between 0.0 and 4.0.");
            } catch (NumberFormatException e) { System.out.println("Enter a valid number."); }
        }
    }
}
