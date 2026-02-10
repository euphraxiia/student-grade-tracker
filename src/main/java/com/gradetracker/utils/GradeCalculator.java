package com.gradetracker.utils;

import com.gradetracker.models.GradeLevel;

// Handles letter grades, GPA and simple predictions
public final class GradeCalculator {

    // Threshold constants avoid magic numbers
    public static final double A_THRESHOLD = 90.0;
    public static final double B_THRESHOLD = 80.0;
    public static final double C_THRESHOLD = 70.0;
    public static final double D_THRESHOLD = 60.0;

    private GradeCalculator() {
    }

    public static GradeLevel toGradeLevel(double percentage) {
        if (percentage >= A_THRESHOLD) {
            return GradeLevel.A;
        } else if (percentage >= B_THRESHOLD) {
            return GradeLevel.B;
        } else if (percentage >= C_THRESHOLD) {
            return GradeLevel.C;
        } else if (percentage >= D_THRESHOLD) {
            return GradeLevel.D;
        } else {
            return GradeLevel.F;
        }
    }

    public static double toGpa(double percentage) {
        GradeLevel level = toGradeLevel(percentage);
        return switch (level) {
            case A -> 4.0;
            case B -> 3.0;
            case C -> 2.0;
            case D -> 1.0;
            case F -> 0.0;
        };
    }

    // Simple prediction: if the student keeps the same average, this is the final mark
    public static double predictFinal(double currentAverage) {
        return currentAverage;
    }
}

