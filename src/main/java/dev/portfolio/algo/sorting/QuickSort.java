package dev.portfolio.algo.sorting;

/**
 * Quick sort (not stable, does not modify the input).
 * Time: O(n log n) average, O(n^2) worst case. Space: O(log n) recursion depth.
 * Pivot is the middle element, so already-sorted input is handled well.
 * Known limitation: arrays with many equal values degrade towards O(n^2) with this partition scheme.
 */
public final class QuickSort {

    private QuickSort() {
    }

    public static int[] sort(int[] input) {
        if (input == null) {
            throw new IllegalArgumentException("array must not be null");
        }
        int[] a = input.clone();
        quickSort(a, 0, a.length - 1);
        return a;
    }

    private static void quickSort(int[] a, int low, int high) {
        while (low < high) {
            int p = partition(a, low, high);
            // recurse into the smaller side, loop on the larger: keeps stack depth O(log n)
            if (p - low < high - p) {
                quickSort(a, low, p - 1);
                low = p + 1;
            } else {
                quickSort(a, p + 1, high);
                high = p - 1;
            }
        }
    }

    private static int partition(int[] a, int low, int high) {
        swap(a, low + (high - low) / 2, high); // move middle element to the end as pivot
        int pivot = a[high];
        int i = low;
        for (int j = low; j < high; j++) {
            if (a[j] < pivot) {
                swap(a, i, j);
                i++;
            }
        }
        swap(a, i, high);
        return i;
    }

    private static void swap(int[] a, int i, int j) {
        int tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }
}
