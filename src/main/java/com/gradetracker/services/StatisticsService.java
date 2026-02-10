package com.gradetracker.services;

import com.gradetracker.algorithms.StatisticalAlgorithms;
import com.gradetracker.models.Student;
import com.gradetracker.utils.ArrayUtils;

import java.util.List;

// Uses statistical algorithms on student data
public class StatisticsService {

    public double calculateClassAverage(List<Student> students) {
        double[] allGrades = collectAllGrades(students);
        return StatisticalAlgorithms.mean(allGrades);
    }

    public double calculateMedian(List<Student> students) {
        double[] allGrades = collectAllGrades(students);
        return StatisticalAlgorithms.median(allGrades);
    }

    public double calculateMode(List<Student> students) {
        double[] allGrades = collectAllGrades(students);
        return StatisticalAlgorithms.mode(allGrades);
    }

    public double calculateStandardDeviation(List<Student> students) {
        double[] allGrades = collectAllGrades(students);
        return StatisticalAlgorithms.standardDeviation(allGrades);
    }

    public double calculatePercentile(List<Student> students, int percentile) {
        double[] allGrades = collectAllGrades(students);
        return StatisticalAlgorithms.percentile(allGrades, percentile);
    }

    public double calculateSubjectAverage(List<Student> students, String subject) {
        double[] subjectGrades = collectSubjectGrades(students, subject);
        return StatisticalAlgorithms.mean(subjectGrades);
    }

    private double[] collectAllGrades(List<Student> students) {
        double[] all = new double[0];
        for (Student s : students) {
            double[] grades = s.getGrades();
            for (double g : grades) {
                all = ArrayUtils.add(all, g);
            }
        }
        return all;
    }

    private double[] collectSubjectGrades(List<Student> students, String subject) {
        double[] subjectGrades = new double[0];
        for (Student s : students) {
            String[] subjects = s.getSubjects();
            double[] grades = s.getGrades();
            for (int i = 0; i < subjects.length; i++) {
                if (subject.equalsIgnoreCase(subjects[i])) {
                    subjectGrades = ArrayUtils.add(subjectGrades, grades[i]);
                }
            }
        }
        return subjectGrades;
    }
}

