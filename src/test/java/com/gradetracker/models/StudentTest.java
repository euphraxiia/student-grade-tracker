package com.gradetracker.models;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

// Tests for Student behaviour
class StudentTest {

    @Test
    void addGrade_increasesCountAndAverage() {
        Student student = new Student("S001", "Vince Meintjies", 2);
        student.addGrade("Math", 80);
        student.addGrade("Science", 90);

        assertThat(student.getGradeCount()).isEqualTo(2);
        assertThat(student.calculateAverage()).isEqualTo(85.0);
    }
}

