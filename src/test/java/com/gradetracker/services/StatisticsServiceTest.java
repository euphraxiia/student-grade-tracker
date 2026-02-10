package com.gradetracker.services;

import com.gradetracker.models.Student;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

// Tests for StatisticsService
class StatisticsServiceTest {

    @Test
    void calculateClassAverage_usesAllGrades() {
        Student s1 = new Student("S001", "Vince Meintjies", 2);
        s1.addGrade("Math", 80);
        s1.addGrade("Science", 90);

        Student s2 = new Student("S002", "Paula van der Lecq", 2);
        s2.addGrade("Math", 70);
        s2.addGrade("Science", 100);

        StatisticsService service = new StatisticsService();
        double avg = service.calculateClassAverage(List.of(s1, s2));

        assertThat(avg).isEqualTo(85.0);
    }
}

