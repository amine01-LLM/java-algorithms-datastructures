package dev.portfolio.algo.sorting;

import java.util.Arrays;

/**
 * Merge sort (stable, does not modify the input).
 * Time: O(n log n). Space: O(n).
 */
public final class MergeSort {

    private MergeSort() {
    }

    public static int[] sort(int[] input) {
        if (input == null) {
            throw new IllegalArgumentException("array must not be null");
        }
        if (input.length <= 1) {
            return input.clone();
        }
        int mid = input.length / 2;
        int[] left = sort(Arrays.copyOfRange(input, 0, mid));
        int[] right = sort(Arrays.copyOfRange(input, mid, input.length));
        return merge(left, right);
    }

    private static int[] merge(int[] left, int[] right) {
        int[] result = new int[left.length + right.length];
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            result[k++] = left[i] <= right[j] ? left[i++] : right[j++]; // <= keeps stability
        }
        while (i < left.length) {
            result[k++] = left[i++];
        }
        while (j < right.length) {
            result[k++] = right[j++];
        }
        return result;
    }
}
