// LeetCode 53: https://leetcode.com/problems/maximum-subarray/
// Kadane's algorithm: O(n) time, O(1) auxiliary space.
// bestEndingHere is the maximum sum of a nonempty subarray ending at i.
// Initialize from the first element to handle all-negative arrays.
class Solution {
    public int maxSubArray(int[] nums) {
        int bestEndingHere = nums[0];
        int best = nums[0];
        for (int i = 1; i < nums.length; i++) {
            bestEndingHere = Math.max(nums[i], bestEndingHere + nums[i]);
            best = Math.max(best, bestEndingHere);
        }
        return best;
    }
}
