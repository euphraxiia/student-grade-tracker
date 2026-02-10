package com.gradetracker.algorithms;

// Linear and binary search on arrays
public final class SearchAlgorithms {

    private SearchAlgorithms() {
    }

    // Linear search, O(n) time
    public static int linearSearch(String[] array, String target) {
        if (array == null || target == null) {
            return -1;
        }
        for (int i = 0; i < array.length; i++) {
            if (target.equalsIgnoreCase(array[i])) {
                return i;
            }
        }
        return -1;
    }

    // Binary search assumes array is sorted, O(log n) time
    public static int binarySearch(double[] sortedArray, double target) {
        int low = 0;
        int high = sortedArray.length - 1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            double value = sortedArray[mid];
            if (value == target) {
                return mid;
            } else if (value < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
}

