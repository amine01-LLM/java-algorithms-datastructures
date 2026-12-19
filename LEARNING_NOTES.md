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
- `SelectionSort`: repeatedly finds the smallest remaining value and swaps it into place. Always O(n^2), but makes few swaps.
- `HeapSort`: turns the array into a max-heap (a tree stored in an array where each parent >= its children), then repeatedly moves the maximum to the end. O(n log n) in every case, no extra memory.
- `SinglyLinkedList<T>`: a chain of nodes where each node holds a value and a reference to the next one. Adding at the front is O(1) because no elements move, but reading by index is O(n) because you must walk the chain.
- `Demo`: a class with `main`, the entry point that makes the code runnable.

## More concepts
- `main` method and classpath: how `java -cp target/classes ...Demo` finds and runs a class.
- Stability: MergeSort and InsertionSort are stable, QuickSort is not.
- Integer overflow: demonstrated in `MidpointOverflowTest`.

- Heap in an array: for index i, children are at 2i+1 and 2i+2 and the parent is at (i-1)/2.

- Generics (`<T>`): one class that works for any element type with compile-time type safety.
- Nested class (`Node`) and anonymous class (the iterator); `Iterable` is what makes `for (x : list)` work.
- Why the list keeps a `tail` reference: it makes addLast O(1) instead of O(n).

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
8. How is a binary heap stored in an array, and how do you find a node's children?
9. Why is heap sort O(n log n) even in the worst case, unlike quick sort?
10. Why is addFirst O(1) on a linked list but O(n) on an array?
11. Why must `remove` update `tail` when the last node is removed?
12. How does `reverse` work with only three references (previous, current, next)?
13. What does implementing `Iterable<T>` give you?
