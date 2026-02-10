package com.gradetracker.utils;

import java.util.Arrays;

// Utility methods that work directly on arrays
public final class ArrayUtils {

    private ArrayUtils() {
    }

    // Adds a value to an array by creating a new array
    public static double[] add(double[] source, double value) {
        double[] result = Arrays.copyOf(source, source.length + 1);
        result[source.length] = value;
        return result;
    }

    // Removes the value at index by shifting elements
    public static double[] removeAt(double[] source, int index) {
        if (index < 0 || index >= source.length) {
            throw new IndexOutOfBoundsException("Index out of range");
        }
        double[] result = new double[source.length - 1];
        for (int i = 0, j = 0; i < source.length; i++) {
            if (i != index) {
                result[j++] = source[i];
            }
        }
        return result;
    }

    // Resizes the array to a new capacity
    public static double[] resize(double[] source, int newSize) {
        return Arrays.copyOf(source, newSize);
    }

    // Copies the array using clone for demonstration
    public static double[] cloneArray(double[] source) {
        return source.clone();
    }
}

