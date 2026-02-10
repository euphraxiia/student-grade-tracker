package com.gradetracker.services;

import com.gradetracker.models.GradeLevel;
import com.gradetracker.models.Student;
import com.gradetracker.utils.GradeCalculator;

import java.util.List;

// Builds text based grade reports and distributions
public class ReportService {

    public String buildStudentReport(Student student, int classRank, int classSize, double percentile,
                                     double highest, double lowest, double median, double stdDev) {
        double average = student.calculateAverage();
        GradeLevel level = GradeCalculator.toGradeLevel(average);

        StringBuilder sb = new StringBuilder();
        sb.append("========================================\n");
        sb.append("    STUDENT GRADE REPORT\n");
        sb.append("========================================\n");
        sb.append("Student ID: ").append(student.getStudentId()).append("\n");
        sb.append("Name: ").append(student.getName()).append("\n");
        sb.append("----------------------------------------\n");
        sb.append("Subject          Grade    Letter\n");
        sb.append("----------------------------------------\n");

        String[] subjects = student.getSubjects();
        double[] grades = student.getGrades();
        for (int i = 0; i < subjects.length; i++) {
            String subject = subjects[i];
            double mark = grades[i];
            GradeLevel subjectLevel = GradeCalculator.toGradeLevel(mark);
            sb.append(String.format("%-16s %-7.2f %-3s%n", subject, mark, subjectLevel));
        }

        sb.append("----------------------------------------\n");
        sb.append(String.format("Overall Average: %.2f    %s%n", average, level));
        sb.append(String.format("Class Rank: %d of %d%n", classRank, classSize));
        sb.append(String.format("Percentile: %.0fth%n", percentile));
        sb.append("----------------------------------------\n");
        sb.append("Statistics:\n");
        sb.append(String.format("  Highest: %.2f%n", highest));
        sb.append(String.format("  Lowest:  %.2f%n", lowest));
        sb.append(String.format("  Median:  %.2f%n", median));
        sb.append(String.format("  Std Dev: %.2f%n", stdDev));
        sb.append("========================================\n");

        return sb.toString();
    }

    public String buildGradeDistribution(List<Student> students) {
        int countA = 0;
        int countB = 0;
        int countC = 0;
        int countD = 0;
        int countF = 0;

        for (Student s : students) {
            double avg = s.calculateAverage();
            GradeLevel level = GradeCalculator.toGradeLevel(avg);
            switch (level) {
                case A -> countA++;
                case B -> countB++;
                case C -> countC++;
                case D -> countD++;
                case F -> countF++;
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Grade Distribution:\n");
        sb.append("A (90-100): ").append(bar(countA)).append(" (").append(countA).append(" students)\n");
        sb.append("B (80-89):  ").append(bar(countB)).append(" (").append(countB).append(" students)\n");
        sb.append("C (70-79):  ").append(bar(countC)).append(" (").append(countC).append(" students)\n");
        sb.append("D (60-69):  ").append(bar(countD)).append(" (").append(countD).append(" students)\n");
        sb.append("F (0-59):   ").append(bar(countF)).append(" (").append(countF).append(" students)\n");
        return sb.toString();
    }

    private String bar(int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append("█");
        }
        if (count == 0) {
            sb.append("-");
        }
        return sb.toString();
    }
}

