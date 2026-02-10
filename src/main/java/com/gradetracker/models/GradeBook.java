package com.gradetracker.models;

import java.util.Arrays;
import java.util.List;

// GradeBook keeps a 2D array for students and subjects
public class GradeBook {

    private final String[] studentIds;
    private final String[] subjects;
    private final double[][] gradesMatrix;

    public GradeBook(List<Student> students, String[] subjects) {
        this.studentIds = new String[students.size()];
        this.subjects = Arrays.copyOf(subjects, subjects.length);
        this.gradesMatrix = new double[students.size()][subjects.length];

        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            studentIds[i] = s.getStudentId();
            double[] studentGrades = s.getGrades();
            String[] studentSubjects = s.getSubjects();
            for (int j = 0; j < this.subjects.length; j++) {
                for (int k = 0; k < studentSubjects.length; k++) {
                    if (this.subjects[j].equalsIgnoreCase(studentSubjects[k])) {
                        gradesMatrix[i][j] = studentGrades[k];
                    }
                }
            }
        }
    }

    public String[] getStudentIds() {
        return Arrays.copyOf(studentIds, studentIds.length);
    }

    public String[] getSubjects() {
        return Arrays.copyOf(subjects, subjects.length);
    }

    public double[][] getGradesMatrix() {
        double[][] copy = new double[gradesMatrix.length][];
        for (int i = 0; i < gradesMatrix.length; i++) {
            copy[i] = Arrays.copyOf(gradesMatrix[i], gradesMatrix[i].length);
        }
        return copy;
    }
}

