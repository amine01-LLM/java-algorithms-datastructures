# Project Status

**Stage:** Core sorting and searching implemented
**Test status:** 20 tests expected (9 verified passing on 2026-12-13 with mvn test, JDK 21; update after running `mvn test` on day 2)

## Completed
- Maven project, JUnit 5, GitHub Actions CI
- BinarySearch with tests, plus midpoint overflow demonstration test
- MergeSort, QuickSort, InsertionSort with tests
- Demo class (runnable)

## Pending
- Heap sort, selection sort
- Linked list, stack, queue
- Trees, graphs, dynamic programming
- Core Java CLI module (expense tracker)

## Known limitations
- QuickSort degrades towards O(n^2) on arrays with many equal values (documented in Javadoc).

## Next development milestone
M1: 20+ tested algorithms, CI badge green, README complete.
