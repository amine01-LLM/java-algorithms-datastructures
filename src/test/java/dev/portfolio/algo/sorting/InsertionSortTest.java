package dev.portfolio.algo.sorting;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class InsertionSortTest {

    @Test
    void sortsTypicalArray() {
        assertArrayEquals(new int[]{1, 2, 3, 5, 8}, InsertionSort.sort(new int[]{5, 2, 8, 1, 3}));
    }

    @Test
    void handlesEmptySingleDuplicatesAndSortedInput() {
        assertArrayEquals(new int[0], InsertionSort.sort(new int[0]));
        assertArrayEquals(new int[]{7}, InsertionSort.sort(new int[]{7}));
        assertArrayEquals(new int[]{1, 1, 2, 2}, InsertionSort.sort(new int[]{2, 1, 2, 1}));
        assertArrayEquals(new int[]{1, 2, 3, 4}, InsertionSort.sort(new int[]{1, 2, 3, 4}));
        assertArrayEquals(new int[]{1, 2, 3, 4}, InsertionSort.sort(new int[]{4, 3, 2, 1}));
    }

    @Test
    void doesNotModifyInput() {
        int[] input = {3, 1, 2};
        InsertionSort.sort(input);
        assertArrayEquals(new int[]{3, 1, 2}, input);
    }

    @Test
    void matchesArraysSortOnRandomData() {
        Random random = new Random(42);
        for (int run = 0; run < 100; run++) {
            int[] input = random.ints(random.nextInt(200), -1000, 1000).toArray();
            int[] expected = input.clone();
            Arrays.sort(expected);
            assertArrayEquals(expected, InsertionSort.sort(input));
        }
    }

    @Test
    void rejectsNullArray() {
        assertThrows(IllegalArgumentException.class, () -> InsertionSort.sort(null));
    }
}
