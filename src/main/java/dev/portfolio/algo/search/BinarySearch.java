package dev.portfolio.algo.search;

/**
 * Binary search on a sorted array.
 * Time: O(log n). Space: O(1).
 */
public final class BinarySearch {

    private BinarySearch() {
    }

    /**
     * @param sorted array sorted in ascending order
     * @param target value to find
     * @return index of target, or -1 if absent (with duplicates, any matching index may be returned)
     */
    public static int search(int[] sorted, int target) {
        if (sorted == null) {
            throw new IllegalArgumentException("array must not be null");
        }
        int low = 0;
        int high = sorted.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2; // avoids int overflow of (low + high)
            if (sorted[mid] == target) {
                return mid;
            } else if (sorted[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
}
