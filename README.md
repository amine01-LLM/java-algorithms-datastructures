# Java Algorithms and Data Structures

Clean, tested Java implementations of classic algorithms and data structures, each with complexity notes.

![CI](../../actions/workflows/ci.yml/badge.svg)

## Contents

| Topic | Implementation | Time | Space |
|---|---|---|---|
| Searching | `BinarySearch` | O(log n) | O(1) |
| Sorting | `MergeSort` | O(n log n) | O(n) |

More are added regularly. See [PROJECT_STATUS.md](PROJECT_STATUS.md).

## Requirements

- Java 21+
- Maven 3.9+

## Run the tests

```bash
mvn test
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
