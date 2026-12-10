class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 0) return 0;
        if(n == 1) return nums[0];
        int [] dp = new int[n];
        Arrays.fill(dp, -1);
        return findLoot(nums, dp, 0);
    }

    public int findLoot(int [] nums, int [] dp, int idx){
        if(idx >= nums.length) return 0;

        if(dp[idx] > 0) return dp[idx];

        int rob = nums[idx] + findLoot(nums, dp, idx + 2);
        int skip = findLoot(nums, dp, idx + 1);

        dp[idx] = Math.max(rob, skip);
        return dp[idx];
    }
}
