package com.gradetracker.services;

import com.gradetracker.exceptions.DuplicateStudentException;
import com.gradetracker.exceptions.StudentNotFoundException;
import com.gradetracker.models.Student;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Service that manages students and basic class statistics
public class GradeService {

    private final List<Student> students = new ArrayList<>();
    private final Map<String, Student> studentById = new HashMap<>();

    public void addStudent(Student student) {
        if (studentById.containsKey(student.getStudentId())) {
            throw new DuplicateStudentException("Student with id " + student.getStudentId() + " already exists");
        }
        students.add(student);
        studentById.put(student.getStudentId(), student);
    }

    public void removeStudent(String id) {
        Student student = studentById.remove(id);
        if (student == null) {
            throw new StudentNotFoundException("Student with id " + id + " not found");
        }
        students.remove(student);
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public Student findStudentById(String id) {
        return studentById.get(id);
    }

    public Student getRequiredStudent(String id) {
        Student student = studentById.get(id);
        if (student == null) {
            throw new StudentNotFoundException("Student with id " + id + " not found");
        }
        return student;
    }

    // Uses array traversal per student to build class average
    public double calculateClassAverage() {
        if (students.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        int count = 0;
        for (Student s : students) {
            double[] grades = s.getGrades();
            for (double g : grades) {
                total += g;
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return total / count;
    }
}

