class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 0) return 0;
        if(n == 1) return nums[0];

        int [] dp1 = new int [n];
        int [] dp2 = new int [n];
        Arrays.fill(dp1, -1);
        Arrays.fill(dp2, -1);

        int robFirst = findLoot(nums, dp1, 0, n - 1);
        int skipFirst = findLoot(nums, dp2, 1, n);

        return Math.max(robFirst, skipFirst);
    }

    public int findLoot(int [] nums, int [] dp, int idx, int max){
        if(idx >= max){
            return 0;
        }

        if(dp[idx] > 0){
            return dp[idx];
        }

        int rob = nums[idx] + findLoot(nums, dp, idx + 2, max);
        int skip = findLoot(nums, dp, idx + 1, max);

        dp[idx] = Math.max(rob, skip);
        return dp[idx];
    }
}
