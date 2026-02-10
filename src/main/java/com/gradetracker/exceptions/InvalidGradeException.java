package com.gradetracker.exceptions;

// Thrown when a grade is outside the valid range
public class InvalidGradeException extends RuntimeException {

    public InvalidGradeException(String message) {
        super(message);
    }
}

