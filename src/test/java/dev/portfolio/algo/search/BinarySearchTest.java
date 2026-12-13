package dev.portfolio.algo.search;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class BinarySearchTest {

    private final int[] data = {1, 3, 5, 7, 9, 11};

    @Test
    void findsExistingElements() {
        for (int i = 0; i < data.length; i++) {
            assertEquals(i, BinarySearch.search(data, data[i]));
        }
    }

    @Test
    void returnsMinusOneWhenAbsent() {
        assertEquals(-1, BinarySearch.search(data, 4));
        assertEquals(-1, BinarySearch.search(data, 0));
        assertEquals(-1, BinarySearch.search(data, 100));
    }

    @Test
    void handlesEmptyAndSingleElementArrays() {
        assertEquals(-1, BinarySearch.search(new int[0], 1));
        assertEquals(0, BinarySearch.search(new int[]{42}, 42));
    }

    @Test
    void rejectsNullArray() {
        assertThrows(IllegalArgumentException.class, () -> BinarySearch.search(null, 1));
    }
}
