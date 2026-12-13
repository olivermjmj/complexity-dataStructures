# Complexity and Data Structures

## Purpose

This project compares the performance and time complexity of different Java data structures.

The benchmarks use `System.nanoTime()`, 500000 elements, one warmup run and five measured runs.

The project uses Java 17 and can be executed through `Main.java`.

## 1. ArrayList vs LinkedList

### Results

| Operation | ArrayList | LinkedList |
|---|---:|---:|
| Get middle | 4420 ns | 1466800 ns |
| Add middle | 86220 ns | 1122500 ns |
| Remove middle | 82520 ns | 1141320 ns |
| Add first 10000 times | 446647020 ns | 192140 ns |

### Time Complexity

| Operation | ArrayList | LinkedList |
|---|---|---|
| Get middle | O(1) | O(n) |
| Add middle | O(n) | O(n) |
| Remove middle | O(n) | O(n) |
| Add first | O(n) | O(1) |

ArrayList provides direct access through indexes but must shift elements when inserting or removing them.

LinkedList must traverse its nodes to find a specific index. Once the node is found, insertion and removal take O(1).

LinkedList is faster when inserting at the beginning because it already has a reference to the first node.

## 2. ArrayList vs HashSet

### Results

| Operation | ArrayList | HashSet |
|---|---:|---:|
| First element | 220 ns | 60 ns |
| Last element | 2213260 ns | 80 ns |
| Missing element | 1987260 ns | 80 ns |

### Time Complexity

| Operation | ArrayList | HashSet |
|---|---|---|
| First element | O(1) | O(1) expected |
| Last element | O(n) | O(1) expected |
| Missing element | O(n) | O(1) expected |

ArrayList searches through its elements sequentially. Finding the last element or a missing element represents the worst case because the entire list must be searched.

HashSet uses hashing to locate elements without searching the entire collection.

ArrayList is useful when indexes, ordering or duplicates are required. HashSet is useful for fast searches and unique elements.

## 3. Comparable, equals() and hashCode()

The Person class uses an ID to identify and compare objects.

| Method | Purpose | Used by |
|---|---|---|
| compareTo() | Determines sorting order | TreeSet |
| equals() | Determines logical equality | HashSet |
| hashCode() | Generates a hash value | HashSet |

Equal objects must have the same hash code. The compareTo method should return 0 when two objects are equal.

All three methods use the person ID to ensure consistency.

### Functional Test

| Operation | TreeSet | HashSet |
|---|---|---|
| Add | true | true |
| Contains | true | true |
| Remove | true | true |

### Performance Results

Average time per operation, measured in batches of 10000 operations.

| Operation | TreeSet | HashSet |
|---|---:|---:|
| Add | 136 ns | 24 ns |
| Contains | 127 ns | 20 ns |
| Remove | 122 ns | 30 ns |

### Time Complexity

| Operation | TreeSet | HashSet |
|---|---|---|
| Add | O(log n) | O(1) expected, amortized |
| Contains | O(log n) | O(1) expected |
| Remove | O(log n) | O(1) expected |

TreeSet uses a balanced binary search tree to keep elements sorted.

HashSet uses hashing to locate elements efficiently but does not guarantee their order.

## 4. PriorityQueue and ArrayDeque

### Time Complexity

| Structure | Insertion | Removal |
|---|---|---|
| PriorityQueue | O(log n) amortized | O(log n) |
| ArrayDeque as queue | O(1) amortized | O(1) |
| ArrayDeque as stack | O(1) amortized | O(1) |

### Removal Order

| Structure | Principle | Element removed |
|---|---|---|
| PriorityQueue | Priority | Element with highest priority |
| ArrayDeque as queue | FIFO | First inserted element |
| ArrayDeque as stack | LIFO | Last inserted element |

### PriorityQueue

PriorityQueue uses a binary heap. Elements may need to move up or down the heap after insertion or removal to maintain the correct priority.

This gives a time complexity of O(log n).

### ArrayDeque

ArrayDeque uses a circular array.

When used as a queue, elements are inserted at the back and removed from the front.

When used as a stack, elements are inserted and removed from the same end.

Unlike PriorityQueue, ArrayDeque does not need to maintain a priority order.

### Amortized Complexity

Most insertions in ArrayDeque take O(1). When the internal array becomes full, it must expand, which takes O(n).

Since expansion only happens occasionally, the amortized cost remains O(1) per insertion.

## Conclusion

| Data Structure | Best suited for |
|---|---|
| ArrayList | Direct access through indexes |
| LinkedList | Insertion and removal at the ends |
| HashSet | Fast searches and unique elements |
| TreeSet | Sorted and unique elements |
| PriorityQueue | Processing elements by priority |
| ArrayDeque | Queues and stacks |

The benchmark results support the expected time complexities.

However, Big O describes how performance scales rather than the exact execution time. Actual performance also depends on hardware, JVM optimization and dataset size.

## Sources

[Java 17 PriorityQueue documentation](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/PriorityQueue.html)

[Java 17 ArrayDeque documentation](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/ArrayDeque.html)
