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

## Questions to answer after learning Java
1. Why is `(low + high) / 2` risky in binary search?
2. What does "stable sort" mean and why does `<=` in `merge` matter?
3. Why does `MergeSort.sort` return a new array instead of modifying the input?
4. What is the difference between O(n log n) time and O(n) extra space here?

## Revisit later
- Generic versions (`Comparable<T>`) of these algorithms.
- Iterative (bottom-up) merge sort.
