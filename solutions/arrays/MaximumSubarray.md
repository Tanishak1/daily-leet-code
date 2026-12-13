# Maximum Subarray (LeetCode 53)

Find the maximum sum of a nonempty contiguous subarray.

## Approach

Kadane's algorithm keeps the best sum ending at the current index. Either start a new subarray at the current value or extend the previous one. The maximum over all ending positions is the answer. Initializing both sums from the first element ensures that all-negative inputs work.

- Time: O(n)
- Auxiliary space: O(1)

## Test cases

| Input | Expected |
|---|---:|
| [-2,1,-3,4,-1,2,1,-5,4] | 6 |
| [-8,-3,-6] | -3 |
| [5] | 5 |
| [0,0,0] | 0 |
| [5,4,-1,7,8] | 23 |

LeetCode acceptance has not been verified.
