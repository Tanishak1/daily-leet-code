class GreedyAndDpTest {
    public static void main(String[] args) {
        JumpGame jump = new JumpGame();
        check(jump.canJump(new int[]{2,3,1,1,4}));
        check(!jump.canJump(new int[]{3,2,1,0,4}));
        check(jump.canJump(new int[]{0}));
        check(!jump.canJump(new int[]{0,1}));
        check(!jump.canJump(new int[]{}));
        ClimbingStairs stairs = new ClimbingStairs();
        check(stairs.climbStairs(1) == 1);
        check(stairs.climbStairs(2) == 2);
        check(stairs.climbStairs(5) == 8);
        check(stairs.climbStairs(45) == 1836311903);
        try { stairs.climbStairs(46); throw new AssertionError("Expected invalid input rejection"); }
        catch (IllegalArgumentException expected) { }
        System.out.println("10 checks passed");
    }
    private static void check(boolean condition) {
        if (!condition) throw new AssertionError("Unexpected result");
    }
}
