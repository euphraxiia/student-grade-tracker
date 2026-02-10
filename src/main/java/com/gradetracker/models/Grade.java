package com.gradetracker.models;

// Represents one grade entry for a subject
public class Grade {

    private final String subjectName;
    private final double value;
    private final double weight;

    public Grade(String subjectName, double value, double weight) {
        this.subjectName = subjectName;
        this.value = value;
        this.weight = weight;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public double getValue() {
        return value;
    }

    public double getWeight() {
        return weight;
    }
}

