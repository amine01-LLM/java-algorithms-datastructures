package dev.portfolio.algo.sorting;

/**
 * Heap sort (not stable, does not modify the input).
 * Time: O(n log n) in every case. Space: O(n) for the copy, O(1) extra.
 * Idea: arrange the array as a max-heap (parent >= children), then repeatedly
 * move the largest element to the end and restore the heap on the rest.
 */
public final class HeapSort {

    private HeapSort() {
    }

    public static int[] sort(int[] input) {
        if (input == null) {
            throw new IllegalArgumentException("array must not be null");
        }
        int[] a = input.clone();
        int n = a.length;

        // build a max-heap, starting from the last parent node
        for (int i = n / 2 - 1; i >= 0; i--) {
            siftDown(a, i, n);
        }
        // move the current maximum to the end, shrink the heap, repair it
        for (int end = n - 1; end > 0; end--) {
            swap(a, 0, end);
            siftDown(a, 0, end);
        }
        return a;
    }

    /** Pushes a[i] down until both children are smaller; heap occupies a[0..size-1]. */
    private static void siftDown(int[] a, int i, int size) {
        while (true) {
            int left = 2 * i + 1;
            int right = left + 1;
            int largest = i;
            if (left < size && a[left] > a[largest]) {
                largest = left;
            }
            if (right < size && a[right] > a[largest]) {
                largest = right;
            }
            if (largest == i) {
                return;
            }
            swap(a, i, largest);
            i = largest;
        }
    }

    private static void swap(int[] a, int i, int j) {
        int tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }
}
