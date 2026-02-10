package com.gradetracker.algorithms;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

// Tests for sorting algorithms
class SortingAlgorithmsTest {

    @Test
    void bubbleSort_sortsRandomArray() {
        double[] values = {5, 1, 4, 2, 8};
        SortingAlgorithms.bubbleSort(values);
        assertThat(values).containsExactly(1, 2, 4, 5, 8);
    }

    @Test
    void selectionSort_handlesDuplicates() {
        double[] values = {3, 3, 2, 1};
        SortingAlgorithms.selectionSort(values);
        assertThat(values).containsExactly(1, 2, 3, 3);
    }

    @Test
    void insertionSort_handlesAlreadySorted() {
        double[] values = {1, 2, 3, 4};
        SortingAlgorithms.insertionSort(values);
        assertThat(values).containsExactly(1, 2, 3, 4);
    }

    @Test
    void quickSort_handlesReverseSorted() {
        double[] values = {5, 4, 3, 2, 1};
        SortingAlgorithms.quickSort(values);
        assertThat(values).containsExactly(1, 2, 3, 4, 5);
    }
}

