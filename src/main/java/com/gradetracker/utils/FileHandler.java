package com.gradetracker.utils;

import com.gradetracker.models.Student;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

// Handles CSV import and export
public final class FileHandler {

    private FileHandler() {
    }

    public static List<Student> importFromCsv(Path path) throws IOException {
        List<Student> students = new ArrayList<>();
        try (Reader reader = Files.newBufferedReader(path)) {
            Iterable<CSVRecord> records = CSVFormat.DEFAULT
                    .withFirstRecordAsHeader()
                    .parse(reader);
            for (CSVRecord record : records) {
                String id = record.get("StudentID");
                String name = record.get("Name");
                Student student = new Student(id, name, 4);
                for (String header : record.toMap().keySet()) {
                    if ("StudentID".equalsIgnoreCase(header) || "Name".equalsIgnoreCase(header)) {
                        continue;
                    }
                    String value = record.get(header);
                    if (value == null || value.isBlank()) {
                        continue;
                    }
                    double grade = Double.parseDouble(value);
                    student.addGrade(header, grade);
                }
                students.add(student);
            }
        }
        return students;
    }

    public static void exportToCsv(Path path, List<Student> students) throws IOException {
        try (Writer writer = Files.newBufferedWriter(path);
             CSVPrinter printer = new CSVPrinter(writer,
                     CSVFormat.DEFAULT.withHeader("StudentID", "Name", "Math", "Science", "English", "History"))) {
            for (Student s : students) {
                double[] grades = s.getGrades();
                String[] subjects = s.getSubjects();
                Double math = null;
                Double science = null;
                Double english = null;
                Double history = null;
                for (int i = 0; i < subjects.length; i++) {
                    String subject = subjects[i];
                    double value = grades[i];
                    if ("Math".equalsIgnoreCase(subject) || "Mathematics".equalsIgnoreCase(subject)) {
                        math = value;
                    } else if ("Science".equalsIgnoreCase(subject)) {
                        science = value;
                    } else if ("English".equalsIgnoreCase(subject)) {
                        english = value;
                    } else if ("History".equalsIgnoreCase(subject)) {
                        history = value;
                    }
                }
                printer.printRecord(
                        s.getStudentId(),
                        s.getName(),
                        math != null ? math : "",
                        science != null ? science : "",
                        english != null ? english : "",
                        history != null ? history : ""
                );
            }
        }
    }
}

