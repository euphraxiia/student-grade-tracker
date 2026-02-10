package com.gradetracker.utils;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

// Tests for basic array operations
class ArrayUtilsTest {

    @Test
    void add_appendsValue() {
        double[] start = {1, 2};
        double[] result = ArrayUtils.add(start, 3);
        assertThat(result).containsExactly(1, 2, 3);
    }

    @Test
    void removeAt_removesElementAtIndex() {
        double[] start = {10, 20, 30};
        double[] result = ArrayUtils.removeAt(start, 1);
        assertThat(result).containsExactly(10, 30);
    }

    @Test
    void resize_changesLength() {
        double[] start = {1, 2, 3};
        double[] result = ArrayUtils.resize(start, 5);
        assertThat(result.length).isEqualTo(5);
        assertThat(result[0]).isEqualTo(1);
        assertThat(result[1]).isEqualTo(2);
        assertThat(result[2]).isEqualTo(3);
    }

    @Test
    void cloneArray_createsSeparateCopy() {
        double[] start = {4, 5};
        double[] copy = ArrayUtils.cloneArray(start);
        assertThat(copy).isNotSameAs(start);
        assertThat(copy).containsExactly(4, 5);
    }
}

