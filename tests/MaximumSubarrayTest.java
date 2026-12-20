class MaximumSubarrayTest {
    public static void main(String[] args) {
        Solution solution = new Solution();
        check(solution.maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}) == 6);
        check(solution.maxSubArray(new int[]{-8, -3, -6}) == -3);
        check(solution.maxSubArray(new int[]{5}) == 5);
        check(solution.maxSubArray(new int[]{0, 0, 0}) == 0);
        check(solution.maxSubArray(new int[]{5, 4, -1, 7, 8}) == 23);
        System.out.println("5 Maximum Subarray checks passed");
    }

    private static void check(boolean condition) {
        if (!condition) throw new AssertionError("Unexpected maximum subarray result");
    }
}
