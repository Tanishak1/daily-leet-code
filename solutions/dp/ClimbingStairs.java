class ClimbingStairs {
    public int climbStairs(int n) {
        if (n < 1 || n > 45) throw new IllegalArgumentException("n must be 1..45");
        int previous = 1, current = 1;
        for (int i = 2; i <= n; i++) {
            int next = previous + current;
            previous = current;
            current = next;
        }
        return current;
    }
}
