class Solution {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        if(nums == null || nums.length == 0) return false;

        int sum = 0;
        for(int num : nums) sum += num;
        if(sum % k != 0) return false;

        int target = sum/k;

        Arrays.sort(nums);
        if(nums[nums.length - 1] > target) return false;

        reverse(nums);
        int [] sides = new int[k];
        return backtrack(nums, 0, sides, target, k);
    }

    public boolean backtrack(int [] nums, int idx, int [] sides, int target, int k){
        if(idx == nums.length){
            for(int side : sides){
                if(side != target){
                    return false;
                }
            }

        return true;
        }

        int num = nums[idx];
        Set<Integer> seen = new HashSet<>();

        for(int i = 0; i < k; i++){
            if(sides[i] + num > target) continue;
            if(seen.contains(sides[i])) continue;

            seen.add(sides[i]);
            sides[i] += num;

            if(backtrack(nums, idx + 1, sides, target, k)) {
                return true;
            }

            sides[i] -= num;
        }
    return false;
    }

    public void reverse(int [] nums){
        int l = 0;
        int r = nums.length - 1;

        while(l < r){
            int temp = nums[l];
            nums[l] = nums[r];
            nums[r] = temp;
            l++;
            r--;
        }
    }
}