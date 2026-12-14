# Learning Notes

## Technologies
- Maven: build tool; `pom.xml` declares Java version and dependencies.
- JUnit 5: testing framework (`@Test`, `assertEquals`, `assertThrows`).
- GitHub Actions: runs the tests automatically on every push.

## Java concepts involved
- `final` class with private constructor: a utility class that cannot be instantiated.
- Arrays, `clone()`, `Arrays.copyOfRange`.
- Recursion (MergeSort).
- Integer overflow and why `low + (high - low) / 2` is used.

## Important classes
- `BinarySearch`: finds a value in a sorted array in O(log n).
- `MergeSort`: divide and conquer; splits, sorts recursively, merges. Stable.

- `QuickSort`: picks a pivot, moves smaller values to its left and larger to its right, repeats on both sides. Fast on average, not stable.
- `InsertionSort`: grows a sorted section from the left, inserting each new element in place. Simple, good for small or nearly sorted data.
- `Demo`: a class with `main`, the entry point that makes the code runnable.

## More concepts
- `main` method and classpath: how `java -cp target/classes ...Demo` finds and runs a class.
- Stability: MergeSort and InsertionSort are stable, QuickSort is not.
- Integer overflow: demonstrated in `MidpointOverflowTest`.

## Questions to answer after learning Java
1. Why is `(low + high) / 2` risky in binary search?
2. What does "stable sort" mean and why does `<=` in `merge` matter?
3. Why does `MergeSort.sort` return a new array instead of modifying the input?
4. What is the difference between O(n log n) time and O(n) extra space here?
5. Why can quick sort be O(n^2), and how does choosing the pivot affect that?
6. When is insertion sort a better choice than merge sort?
7. Why does QuickSort recurse into the smaller side first?

## Revisit later
- Generic versions (`Comparable<T>`) of these algorithms.
- Iterative (bottom-up) merge sort.
