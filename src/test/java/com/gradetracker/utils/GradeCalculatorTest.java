package com.gradetracker.utils;

import com.gradetracker.models.GradeLevel;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

// Tests for grade conversion and GPA
class GradeCalculatorTest {

    @ParameterizedTest
    @CsvSource({
            "89.9, B",
            "90.0, A",
            "100.0, A",
            "79.9, C",
            "60.0, D",
            "59.9, F"
    })
    void toGradeLevel_handlesBoundaries(double percentage, GradeLevel expected) {
        GradeLevel level = GradeCalculator.toGradeLevel(percentage);
        assertThat(level).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource({
            "95.0, 4.0",
            "85.0, 3.0",
            "75.0, 2.0",
            "65.0, 1.0",
            "50.0, 0.0"
    })
    void toGpa_mapsToScale(double percentage, double expectedGpa) {
        double gpa = GradeCalculator.toGpa(percentage);
        assertThat(gpa).isEqualTo(expectedGpa);
    }
}

