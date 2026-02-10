package com.gradetracker.algorithms;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

// Tests for statistical algorithms
class StatisticalAlgorithmsTest {

    @Test
    void mean_calculatesCorrectAverage() {
        double[] values = {80, 90, 100};
        double mean = StatisticalAlgorithms.mean(values);
        assertThat(mean).isEqualTo(90.0);
    }

    @Test
    void median_handlesOddAndEven() {
        double[] odd = {1, 3, 2};
        double[] even = {1, 2, 3, 4};
        assertThat(StatisticalAlgorithms.median(odd)).isEqualTo(2.0);
        assertThat(StatisticalAlgorithms.median(even)).isEqualTo(2.5);
    }

    @Test
    void mode_handlesSingleMode() {
        double[] values = {1, 1, 2, 3};
        double mode = StatisticalAlgorithms.mode(values);
        assertThat(mode).isEqualTo(1.0);
    }

    @Test
    void standardDeviation_handlesSameValues() {
        double[] values = {5, 5, 5};
        double sd = StatisticalAlgorithms.standardDeviation(values);
        assertThat(sd).isEqualTo(0.0);
    }

    @Test
    void percentile_handlesBasicCase() {
        double[] values = {10, 20, 30, 40, 50};
        double p50 = StatisticalAlgorithms.percentile(values, 50);
        assertThat(p50).isEqualTo(30.0);
    }
}

