package com.gradetracker.services;

import java.util.List;

import com.gradetracker.algorithms.SearchAlgorithms;
import com.gradetracker.models.Student;

// Handles searching for learners using arrays and classic search algorithms
public class SearchService {

    // Simple linear search by learner id over a List
    public Student searchByIdLinear(List<Student> students, String id) {
        if (students == null || id == null) {
            return null;
        }
        for (Student s : students) {
            if (s.getStudentId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    // Simple linear search by learner name over a List
    public Student searchByNameLinear(List<Student> students, String name) {
        if (students == null || name == null) {
            return null;
        }
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                return s;
            }
        }
        return null;
    }

    // Uses binary search on an array of averages (must be sorted beforehand)
    public int searchAverageWithBinary(Student[] sortedStudents, double targetAverage) {
        if (sortedStudents == null || sortedStudents.length == 0) {
            return -1;
        }
        double[] averages = new double[sortedStudents.length];
        for (int i = 0; i < sortedStudents.length; i++) {
            averages[i] = sortedStudents[i].calculateAverage();
        }
        return SearchAlgorithms.binarySearch(averages, targetAverage);
    }
}
