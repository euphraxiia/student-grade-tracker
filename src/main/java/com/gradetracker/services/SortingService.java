package com.gradetracker.services;

import com.gradetracker.models.Student;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

// Sorts students by different criteria using array based algorithms
public class SortingService {

    // Insertion sort on an array of students by name
    public Student[] sortByName(List<Student> students) {
        Student[] array = students.toArray(new Student[0]);
        for (int i = 1; i < array.length; i++) {
            Student key = array[i];
            int j = i - 1;
            while (j >= 0 && array[j].getName().compareToIgnoreCase(key.getName()) > 0) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
        return array;
    }

    // Selection sort by average mark, highest first
    public Student[] sortByAverageDescending(List<Student> students) {
        Student[] array = students.toArray(new Student[0]);
        for (int i = 0; i < array.length - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < array.length; j++) {
                if (array[j].calculateAverage() > array[maxIndex].calculateAverage()) {
                    maxIndex = j;
                }
            }
            Student temp = array[i];
            array[i] = array[maxIndex];
            array[maxIndex] = temp;
        }
        return array;
    }

    // Uses Arrays.sort with a Comparator to show library sort
    public Student[] sortById(List<Student> students) {
        Student[] array = students.toArray(new Student[0]);
        Arrays.sort(array, Comparator.comparing(Student::getStudentId));
        return array;
    }
}

