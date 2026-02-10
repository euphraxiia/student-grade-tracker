package com.gradetracker.exceptions;

// Thrown when a student with the same id already exists
public class DuplicateStudentException extends RuntimeException {

    public DuplicateStudentException(String message) {
        super(message);
    }
}

