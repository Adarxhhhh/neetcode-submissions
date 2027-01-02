class Solution {
    public int splitArray(int[] nums, int k) {
        int l = 0;
        int r = 0;

        for(int num : nums){
            l = Math.max(l, num);
            r += num;
        }

        while(l <= r){
            int mid = l + (r - l)/2;
            int sum = 0;
            int currK = 1;

            for(int num : nums){
                if(sum + num > mid){
                    currK++;
                    sum = num;
                }else{
                    sum += num;
                }
            }

            if(currK <= k){
                r = mid - 1;
            }else{
                l = mid + 1;
            }
        }
    return l;
    }
}