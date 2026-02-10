package com.gradetracker.algorithms;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

// Tests for search algorithms
class SearchAlgorithmsTest {

    @Test
    void linearSearch_findsFirstMatch() {
        String[] names = {"Alexa", "Charmaine", "Alexa"};
        int index = SearchAlgorithms.linearSearch(names, "Alexa");
        assertThat(index).isEqualTo(0);
    }

    @Test
    void linearSearch_returnsMinusOneWhenNotFound() {
        String[] names = {"Alexa", "Charmaine"};
        int index = SearchAlgorithms.linearSearch(names, "Marko");
        assertThat(index).isEqualTo(-1);
    }

    @Test
    void binarySearch_findsInMiddle() {
        double[] values = {10, 20, 30, 40, 50};
        int index = SearchAlgorithms.binarySearch(values, 30);
        assertThat(index).isEqualTo(2);
    }

    @Test
    void binarySearch_returnsMinusOneWhenNotFound() {
        double[] values = {10, 20, 30, 40, 50};
        int index = SearchAlgorithms.binarySearch(values, 35);
        assertThat(index).isEqualTo(-1);
    }
}

