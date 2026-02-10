package com.gradetracker.utils;

import com.gradetracker.models.Student;

import java.util.List;

// Handles console output
public class ConsoleDisplay {

    public void showMainMenu() {
        System.out.println("===================================");
        System.out.println("     Student Grade Tracker");
        System.out.println("===================================");
        System.out.println("1. Add student");
        System.out.println("2. Add grade for student");
        System.out.println("3. View all students");
        System.out.println("4. View student average");
        System.out.println("5. View class average");
        System.out.println("6. Sort students by name");
        System.out.println("7. Grade distribution");
        System.out.println("8. Import students from CSV");
        System.out.println("9. Export students to CSV");
        System.out.println("10. Generate report for student");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    public void showAllStudents(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No students in the system yet.");
            return;
        }
        System.out.println("Students:");
        for (Student s : students) {
            System.out.printf("- %s (%s), average: %.2f%n",
                    s.getName(),
                    s.getStudentId(),
                    s.calculateAverage());
        }
    }
}

