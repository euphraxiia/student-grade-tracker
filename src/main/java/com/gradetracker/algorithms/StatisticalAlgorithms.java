package com.gradetracker.algorithms;

import java.util.Arrays;

// Statistical functions built on arrays
public final class StatisticalAlgorithms {

    private StatisticalAlgorithms() {
    }

    // Mean, O(n) time
    public static double mean(double[] values) {
        if (values == null || values.length == 0) {
            return 0.0;
        }
        double sum = 0.0;
        for (double v : values) {
            sum += v;
        }
        return sum / values.length;
    }

    // Median, O(n log n) because of sort
    public static double median(double[] values) {
        if (values == null || values.length == 0) {
            return 0.0;
        }
        double[] copy = Arrays.copyOf(values, values.length);
        Arrays.sort(copy);
        int n = copy.length;
        if (n % 2 == 1) {
            return copy[n / 2];
        } else {
            return (copy[n / 2 - 1] + copy[n / 2]) / 2.0;
        }
    }

    // Mode, O(n log n) due to sort
    public static double mode(double[] values) {
        if (values == null || values.length == 0) {
            return 0.0;
        }
        double[] copy = Arrays.copyOf(values, values.length);
        Arrays.sort(copy);
        double mode = copy[0];
        int maxCount = 1;
        int currentCount = 1;
        for (int i = 1; i < copy.length; i++) {
            if (copy[i] == copy[i - 1]) {
                currentCount++;
            } else {
                if (currentCount > maxCount) {
                    maxCount = currentCount;
                    mode = copy[i - 1];
                }
                currentCount = 1;
            }
        }
        if (currentCount > maxCount) {
            mode = copy[copy.length - 1];
        }
        return mode;
    }

    // Population standard deviation, O(n) time
    public static double standardDeviation(double[] values) {
        if (values == null || values.length == 0) {
            return 0.0;
        }
        double mean = mean(values);
        double sumSquaredDiff = 0.0;
        for (double v : values) {
            double diff = v - mean;
            sumSquaredDiff += diff * diff;
        }
        return Math.sqrt(sumSquaredDiff / values.length);
    }

    // Percentile using nearest-rank method, O(n log n) due to sort
    public static double percentile(double[] values, int percentile) {
        if (values == null || values.length == 0) {
            return 0.0;
        }
        if (percentile <= 0) {
            return Arrays.stream(values).min().orElse(0.0);
        }
        if (percentile >= 100) {
            return Arrays.stream(values).max().orElse(0.0);
        }
        double[] copy = Arrays.copyOf(values, values.length);
        Arrays.sort(copy);
        double rank = percentile / 100.0 * (copy.length - 1);
        int lowIndex = (int) Math.floor(rank);
        int highIndex = (int) Math.ceil(rank);
        if (lowIndex == highIndex) {
            return copy[lowIndex];
        }
        double weight = rank - lowIndex;
        return copy[lowIndex] * (1 - weight) + copy[highIndex] * weight;
    }
}

