package com.gradetracker;

import com.gradetracker.models.Student;
import com.gradetracker.services.GradeService;
import com.gradetracker.services.ReportService;
import com.gradetracker.services.SortingService;
import com.gradetracker.services.StatisticsService;
import com.gradetracker.utils.ConsoleDisplay;
import com.gradetracker.utils.FileHandler;
import com.gradetracker.utils.InputValidator;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.Scanner;

// Simple console menu to manage students and grades
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GradeService gradeService = new GradeService();
        ConsoleDisplay display = new ConsoleDisplay();
        SortingService sortingService = new SortingService();
        StatisticsService statisticsService = new StatisticsService();
        ReportService reportService = new ReportService();

        boolean running = true;
        while (running) {
            display.showMainMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> addStudent(scanner, gradeService);
                case "2" -> addGrade(scanner, gradeService);
                case "3" -> display.showAllStudents(gradeService.getAllStudents());
                case "4" -> displayStudentAverage(scanner, gradeService);
                case "5" -> displayClassAverage(gradeService, statisticsService);
                case "6" -> sortAndDisplayByName(gradeService, sortingService, display);
                case "7" -> showGradeDistribution(gradeService, reportService);
                case "8" -> importFromCsv(scanner, gradeService);
                case "9" -> exportToCsv(scanner, gradeService);
                case "10" -> generateReportForStudent(scanner, gradeService, statisticsService, reportService);
                case "0" -> running = false;
                default -> System.out.println("Please choose a valid option.");
            }
        }
    }

    private static void addStudent(Scanner scanner, GradeService gradeService) {
        System.out.print("Enter student ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter name: ");
        String name = scanner.nextLine().trim();
        Student student = new Student(id, name, 4);
        gradeService.addStudent(student);
        System.out.println("Student added.");
    }

    private static void addGrade(Scanner scanner, GradeService gradeService) {
        System.out.print("Enter student ID: ");
        String id = scanner.nextLine().trim();
        Student student = gradeService.findStudentById(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.print("Enter subject: ");
        String subject = scanner.nextLine().trim();
        System.out.print("Enter grade (0-100): ");
        double grade = InputValidator.readGrade(scanner);
        student.addGrade(subject, grade);
        System.out.println("Grade added.");
    }

    private static void displayStudentAverage(Scanner scanner, GradeService gradeService) {
        System.out.print("Enter student ID: ");
        String id = scanner.nextLine().trim();
        Student student = gradeService.findStudentById(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        double average = student.calculateAverage();
        System.out.printf("Average for %s (%s): %.2f%n", student.getName(), student.getStudentId(), average);
    }

    private static void displayClassAverage(GradeService gradeService, StatisticsService statisticsService) {
        double average = statisticsService.calculateClassAverage(gradeService.getAllStudents());
        System.out.printf("Class average: %.2f%n", average);
    }

    private static void sortAndDisplayByName(GradeService gradeService, SortingService sortingService, ConsoleDisplay display) {
        Student[] sorted = sortingService.sortByName(gradeService.getAllStudents());
        display.showAllStudents(java.util.Arrays.asList(sorted));
    }

    private static void showGradeDistribution(GradeService gradeService, ReportService reportService) {
        String dist = reportService.buildGradeDistribution(gradeService.getAllStudents());
        System.out.println(dist);
    }

    private static void importFromCsv(Scanner scanner, GradeService gradeService) {
        System.out.print("Enter CSV path (or press Enter for resources/sample_students.csv): ");
        String pathInput = scanner.nextLine().trim();
        String path = pathInput.isEmpty()
                ? "resources/sample_students.csv"
                : pathInput;
        try {
            var imported = FileHandler.importFromCsv(Paths.get(path));
            for (Student s : imported) {
                gradeService.addStudent(s);
            }
            System.out.println("Imported " + imported.size() + " students.");
        } catch (IOException e) {
            System.out.println("Could not read CSV file: " + e.getMessage());
        }
    }

    private static void exportToCsv(Scanner scanner, GradeService gradeService) {
        System.out.print("Enter output CSV path: ");
        String path = scanner.nextLine().trim();
        if (path.isEmpty()) {
            System.out.println("Path cannot be empty.");
            return;
        }
        try {
            FileHandler.exportToCsv(Paths.get(path), gradeService.getAllStudents());
            System.out.println("Exported students to " + path);
        } catch (IOException e) {
            System.out.println("Could not write CSV file: " + e.getMessage());
        }
    }

    private static void generateReportForStudent(Scanner scanner,
                                                 GradeService gradeService,
                                                 StatisticsService statisticsService,
                                                 ReportService reportService) {
        System.out.print("Enter student ID: ");
        String id = scanner.nextLine().trim();
        Student student = gradeService.findStudentById(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        var students = gradeService.getAllStudents();
        double[] allGrades = students.stream()
                .flatMapToDouble(s -> java.util.Arrays.stream(s.getGrades()))
                .toArray();
        if (allGrades.length == 0) {
            System.out.println("No grades in the system yet.");
            return;
        }
        double highest = java.util.Arrays.stream(allGrades).max().orElse(0.0);
        double lowest = java.util.Arrays.stream(allGrades).min().orElse(0.0);
        double median = statisticsService.calculateMedian(students);
        double stdDev = statisticsService.calculateStandardDeviation(students);
        double percentile = statisticsService.calculatePercentile(students, 89);

        // Class rank based on average (simple descending sort)
        var sortingService = new SortingService();
        Student[] sorted = sortingService.sortByAverageDescending(students);
        int rank = 1;
        for (int i = 0; i < sorted.length; i++) {
            if (sorted[i].getStudentId().equals(student.getStudentId())) {
                rank = i + 1;
                break;
            }
        }

        String report = reportService.buildStudentReport(
                student,
                rank,
                students.size(),
                percentile,
                highest,
                lowest,
                median,
                stdDev
        );
        System.out.println(report);
    }
}

