package com.gradetracker.models;

import com.gradetracker.exceptions.InvalidGradeException;

import java.util.Arrays;

// Represents one student with arrays for subjects and grades
public class Student extends Person implements Gradeable, Sortable {

    private final String studentId;
    private String name;
    private String[] subjects;
    private double[] grades;
    private int gradeCount;

    public Student(String studentId, String name, int initialCapacity) {
        super(name);
        this.studentId = studentId;
        this.name = name;
        this.subjects = new String[initialCapacity];
        this.grades = new double[initialCapacity];
        this.gradeCount = 0;
    }

    public String getStudentId() {
        return studentId;
    }

    @Override
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getGradeCount() {
        return gradeCount;
    }

    public double[] getGrades() {
        return Arrays.copyOf(grades, gradeCount);
    }

    public String[] getSubjects() {
        return Arrays.copyOf(subjects, gradeCount);
    }

    // Adds a subject and grade, resizes arrays when needed
    public void addGrade(String subject, double grade) {
        if (grade < 0 || grade > 100) {
            throw new InvalidGradeException("Grade must be between 0 and 100");
        }
        if (gradeCount == grades.length) {
            int newSize = grades.length == 0 ? 4 : grades.length * 2;
            subjects = Arrays.copyOf(subjects, newSize);
            grades = Arrays.copyOf(grades, newSize);
        }
        subjects[gradeCount] = subject;
        grades[gradeCount] = grade;
        gradeCount++;
    }

    // Updates grade at index
    public void updateGrade(int index, double grade) {
        if (index < 0 || index >= gradeCount) {
            throw new IndexOutOfBoundsException("Invalid grade index");
        }
        grades[index] = grade;
    }

    // Calculates the average grade using 1D array traversal
    @Override
    public double calculateAverage() {
        if (gradeCount == 0) {
            return 0.0;
        }
        double total = 0.0;
        for (int i = 0; i < gradeCount; i++) {
            total += grades[i];
        }
        return total / gradeCount;
    }

    @Override
    public double getAverageForSorting() {
        return calculateAverage();
    }

    @Override
    public String getNameForSorting() {
        return getName();
    }
}

