package dev.portfolio.algo.sorting;

/**
 * Selection sort (not stable, does not modify the input).
 * Time: O(n^2) in every case. Space: O(n) for the copy, O(1) extra.
 * Performs at most n - 1 swaps, which matters when writes are expensive.
 */
public final class SelectionSort {

    private SelectionSort() {
    }

    public static int[] sort(int[] input) {
        if (input == null) {
            throw new IllegalArgumentException("array must not be null");
        }
        int[] a = input.clone();
        for (int i = 0; i < a.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < a[min]) {
                    min = j;
                }
            }
            if (min != i) {
                int tmp = a[i];
                a[i] = a[min];
                a[min] = tmp;
            }
        }
        return a;
    }
}
