package com.gradetracker.models;

import java.util.List;

// Simple course that groups students
public class Course {

    private final String courseCode;
    private final String courseName;
    private final List<Student> students;

    public Course(String courseCode, String courseName, List<Student> students) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.students = students;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public List<Student> getStudents() {
        return students;
    }
}

