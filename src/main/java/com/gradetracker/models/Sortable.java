package com.gradetracker.models;

// Interface used to show simple sorting behaviour
public interface Sortable {

    // Returns a value that can be used when sorting by average
    double getAverageForSorting();

    // Returns a name used when sorting by name
    String getNameForSorting();
}

