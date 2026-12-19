# Java Algorithms and Data Structures

Clean, tested Java implementations of classic algorithms and data structures, each with complexity notes.

![CI](https://github.com/amine01-LLM/java-algorithms-datastructures/actions/workflows/ci.yml/badge.svg)

## Contents

| Topic | Implementation | Time | Space |
|---|---|---|---|
| Searching | `BinarySearch` | O(log n) | O(1) |
| Sorting | `MergeSort` | O(n log n) | O(n) |
| Sorting | `QuickSort` | O(n log n) avg, O(n^2) worst | O(log n) |
| Sorting | `InsertionSort` | O(n^2), O(n) if sorted | O(1) extra |
| Sorting | `SelectionSort` | O(n^2) | O(1) extra |
| Sorting | `HeapSort` | O(n log n) | O(1) extra |

More are added regularly. See [PROJECT_STATUS.md](PROJECT_STATUS.md).

## Requirements

- Java 21+
- Maven 3.9+

## Run the tests

```bash
mvn test
```

## Data structures

| Structure | Operations | Notes |
|---|---|---|
| `SinglyLinkedList<T>` | addFirst/addLast/removeFirst O(1); get/contains/remove/reverse O(n) | Generic, iterable, no null elements |

## Run the demo

```bash
mvn -q compile
java -cp target/classes dev.portfolio.algo.Demo
```

## Project layout

```
src/main/java/dev/portfolio/algo/<topic>/   implementations
src/test/java/dev/portfolio/algo/<topic>/   JUnit 5 tests
```

## Conventions

- Every algorithm has unit tests covering edge cases (empty, single element, duplicates, null).
- Complexity is documented in Javadoc.
- Commits follow Conventional Commits.

## Future improvements

Linked lists, stacks and queues, trees, graphs, dynamic programming.
