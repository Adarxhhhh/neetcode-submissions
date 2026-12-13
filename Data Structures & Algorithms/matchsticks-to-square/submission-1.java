class Solution {
    public boolean makesquare(int[] ma) {
        if(ma == null || ma.length == 0) return false;
        int sum = 0;
        for(int m : ma){
            sum += m;
        }

        if(sum % 4 != 0) return false;
        int target = sum / 4;
        Arrays.sort(ma);
        if(ma[ma.length - 1] > target) return false;
        int [] sides = new int[4];
        reverse(ma);
        return backtrack(ma, 0, sides, target);
    }

    public boolean backtrack(int [] ma, int idx, int [] sides, int target){
        if(idx == ma.length){
            return sides[0] == target && sides[1] == target &&
                    sides[2] == target && sides[3] == target;
        }

        int m = ma[idx];
        Set<Integer> seen = new HashSet<>();

        for(int i = 0; i < 4; i++){
            if(sides[i] + m > target) continue;
            if(seen.contains(sides[i])) continue;

            sides[i] += m;
            seen.add(sides[i]);

            if(backtrack(ma, idx + 1, sides, target)) return true;

            sides[i] -= m; 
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