package dev.portfolio.algo;

import dev.portfolio.algo.search.BinarySearch;
import dev.portfolio.algo.sorting.HeapSort;
import dev.portfolio.algo.sorting.InsertionSort;
import dev.portfolio.algo.sorting.MergeSort;
import dev.portfolio.algo.sorting.QuickSort;
import dev.portfolio.algo.sorting.SelectionSort;
import java.util.Arrays;

/** Small runnable demo so the algorithms can be seen in action. */
public final class Demo {

    private Demo() {
    }

    public static void main(String[] args) {
        int[] data = {38, 27, 43, 3, 9, 82, 10};
        System.out.println("Input:          " + Arrays.toString(data));
        System.out.println("Insertion sort: " + Arrays.toString(InsertionSort.sort(data)));
        System.out.println("Selection sort: " + Arrays.toString(SelectionSort.sort(data)));
        System.out.println("Heap sort:      " + Arrays.toString(HeapSort.sort(data)));
        System.out.println("Merge sort:     " + Arrays.toString(MergeSort.sort(data)));
        int[] sorted = QuickSort.sort(data);
        System.out.println("Quick sort:     " + Arrays.toString(sorted));

        int target = 43;
        System.out.println("Binary search for " + target + " -> index " + BinarySearch.search(sorted, target));
        System.out.println("Binary search for 5  -> index " + BinarySearch.search(sorted, 5));
    }
}
