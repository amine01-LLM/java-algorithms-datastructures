package dev.portfolio.algo.sorting;

/**
 * Insertion sort (stable, does not modify the input).
 * Time: O(n^2) worst/average, O(n) when already sorted. Space: O(n) for the copy, O(1) extra.
 */
public final class InsertionSort {

    private InsertionSort() {
    }

    public static int[] sort(int[] input) {
        if (input == null) {
            throw new IllegalArgumentException("array must not be null");
        }
        int[] a = input.clone();
        for (int i = 1; i < a.length; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= 0 && a[j] > key) { // strict > keeps stability
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
        return a;
    }
}
