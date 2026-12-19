class JumpGame {
    public boolean canJump(int[] nums) {
        if (nums.length == 0) return false;
        int farthest = 0;
        for (int i = 0; i <= farthest && i < nums.length; i++) {
            if (nums[i] >= nums.length - 1 - i) return true;
            farthest = Math.max(farthest, i + nums[i]);
        }
        return false;
    }
}
