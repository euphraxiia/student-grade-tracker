package com.gradetracker.algorithms;

// Classic sorting algorithms using arrays
public final class SortingAlgorithms {

    private SortingAlgorithms() {
    }

    // Bubble sort, O(n^2) time, O(1) space
    public static void bubbleSort(double[] array) {
        boolean swapped = true;
        int n = array.length;
        while (swapped) {
            swapped = false;
            for (int i = 1; i < n; i++) {
                if (array[i - 1] > array[i]) {
                    double temp = array[i];
                    array[i] = array[i - 1];
                    array[i - 1] = temp;
                    swapped = true;
                }
            }
            n--;
        }
    }

    // Selection sort, O(n^2) time, O(1) space
    public static void selectionSort(double[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < array.length; j++) {
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }
            double temp = array[i];
            array[i] = array[minIndex];
            array[minIndex] = temp;
        }
    }

    // Insertion sort, O(n^2) time worst case, O(1) space
    public static void insertionSort(double[] array) {
        for (int i = 1; i < array.length; i++) {
            double key = array[i];
            int j = i - 1;
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
    }

    // Quick sort, average O(n log n) time, O(log n) space due to recursion
    public static void quickSort(double[] array) {
        quickSort(array, 0, array.length - 1);
    }

    private static void quickSort(double[] array, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(array, low, high);
            quickSort(array, low, pivotIndex - 1);
            quickSort(array, pivotIndex + 1, high);
        }
    }

    private static int partition(double[] array, int low, int high) {
        double pivot = array[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (array[j] <= pivot) {
                i++;
                double temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }
        double temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;
        return i + 1;
    }
}

