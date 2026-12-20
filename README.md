# Daily LeetCode Practice

Java algorithm practice repository maintained by Tanishak Tyagi.

[LeetCode profile](https://leetcode.com/u/Tanishak_tyagi1/) · [GitHub profile](https://github.com/Tanishak1) · [CI status](https://github.com/Tanishak1/daily-leet-code/actions)

## Progress dashboard

| Metric | Repository progress |
|---|---:|
| Java solutions committed | 12 |
| Easy | 8 |
| Medium | 4 |
| Hard | 0 |
| Local test checks | 23 across three standalone test suites |
| LeetCode accepted submissions verified | Not verified |

These figures describe the files currently tracked here, not the user's official LeetCode account statistics.

## Problem index

| # | Problem | Difficulty | Topic | Solution | LeetCode acceptance |
|---|---|---|---|---|---|
| 1 | [Two Sum](https://leetcode.com/problems/two-sum/) | Easy | Hash Map | [Java](solutions/arrays/TwoSum.java) | Unverified |
| 121 | [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Arrays | [Java](solutions/arrays/BestTimeToBuyAndSellStock.java) | Unverified |
| 217 | [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | Easy | Hash Set | [Java](solutions/arrays/ContainsDuplicate.java) | Unverified |
| 242 | [Valid Anagram](https://leetcode.com/problems/valid-anagram/) | Easy | Hash Map | [Java](solutions/strings/ValidAnagram.java) | Unverified |
| 3 | [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | Medium | Sliding Window | [Java](solutions/strings/LongestSubstringWithoutRepeatingCharacters.java) | Unverified |

| 20 | [Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | Easy | Stack | [Java](solutions/stack/ValidParentheses.java) | Unverified |
| 238 | [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | Medium | Prefix/Suffix Products | [Java](solutions/arrays/ProductOfArrayExceptSelf.java) | Unverified |

| 53 | [Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | Medium | Kadane's Algorithm | [Java](solutions/arrays/MaximumSubarray.java) · [Explanation](solutions/arrays/MaximumSubarray.md) | Unverified |

| 704 | [Binary Search](https://leetcode.com/problems/binary-search/) | Easy | Binary Search | [Java](solutions/arrays/BinarySearch.java) | Unverified |
| 283 | [Move Zeroes](https://leetcode.com/problems/move-zeroes/) | Easy | Two Pointers | [Java](solutions/arrays/MoveZeroes.java) | Unverified |
| 55 | [Jump Game](https://leetcode.com/problems/jump-game/) | Medium | Greedy | [Java](solutions/arrays/JumpGame.java) | Unverified |
| 70 | [Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Dynamic Programming | [Java](solutions/dp/ClimbingStairs.java) | Unverified |

## Greedy and DP notes

Jump Game maintains the farthest reachable index; it stops when the next index is unreachable. Climbing Stairs uses the recurrence f(n) = f(n-1) + f(n-2), keeping only two previous values. Both use O(n) time and O(1) auxiliary space.

Run the standalone tests from the repository root:

```sh
mkdir -p /tmp/dsa-tests
javac -d /tmp/dsa-tests solutions/arrays/JumpGame.java solutions/dp/ClimbingStairs.java tests/GreedyAndDpTest.java
java -cp /tmp/dsa-tests GreedyAndDpTest
javac -d /tmp/dsa-tests solutions/arrays/MaximumSubarray.java tests/MaximumSubarrayTest.java
java -cp /tmp/dsa-tests MaximumSubarrayTest
```

## Maximum Subarray test coverage

`tests/MaximumSubarrayTest.java` checks the standard mixed-sign example, an all-negative array, a single-element array, all-zero values, and a mixed array whose maximum subarray ends at the final element. Run it with the third command above.

## Quality checks

- **Java Validation:** compiles each Java solution independently using Java 21.
- **Java Solution Tests:** runs configured test cases; standalone tests can also be run with the commands above.
- A committed solution is not proof of an accepted LeetCode submission.
- CI passing does not guarantee complete correctness against hidden test cases.
- New entries should include explanation, complexity, and tests before marking them reviewed.

## Contribution guidelines

1. Add a distinct solution with the original LeetCode problem link.
2. Explain the algorithm and time/space complexity.
3. Add meaningful tests and run CI.
4. Use descriptive commit messages and PRs.
5. Do not create fake activity, duplicate commits, or fabricated acceptance claims.
