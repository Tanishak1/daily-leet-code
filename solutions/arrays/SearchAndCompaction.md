# Binary Search and Move Zeroes

## Binary Search (704)
[Problem](https://leetcode.com/problems/binary-search/)
The input must be sorted. If the target exists, it remains within the inclusive interval [left, right]. Each comparison removes at least half of the remaining search interval. The midpoint expression avoids integer overflow.
Time: O(log n); auxiliary space: O(1).

## Move Zeroes (283)
[Problem](https://leetcode.com/problems/move-zeroes/)
The write pointer marks the end of the stable nonzero prefix. Copy each nonzero value forward, then fill the remaining positions with zeroes. The write pointer never overtakes the read position.
Time: O(n); auxiliary space: O(1).

## Run the standalone tests
From the repository root:
```sh
mkdir -p /tmp/array-dsa-tests
javac -d /tmp/array-dsa-tests solutions/arrays/BinarySearch.java solutions/arrays/MoveZeroes.java tests/ArraySearchAndCompactionTest.java
java -cp /tmp/array-dsa-tests ArraySearchAndCompactionTest
```
These tests are not evidence of an accepted LeetCode submission.
