package com.gradetracker.models;

// Simple subject with a name and weight
public class Subject {

    private final String name;
    private final double weight;

    public Subject(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }
}

