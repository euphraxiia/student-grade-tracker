package com.gradetracker.utils;

import java.util.Scanner;

// Handles simple input validation for grades
public final class InputValidator {

    private InputValidator() {
    }

    public static double readGrade(Scanner scanner) {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(line);
                if (value < 0 || value > 100) {
                    System.out.print("Grade must be between 0 and 100. Try again: ");
                    continue;
                }
                return value;
            } catch (NumberFormatException ex) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}

