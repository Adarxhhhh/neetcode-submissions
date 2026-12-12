class Solution {
    public int splitArray(int[] nums, int k) {
        int low = 0;
        int high = 0;

        for(int num : nums){
            low = Math.max(low, num);
            high += num;
        }

        while(low <= high){
            int mid = low + (high - low)/2;
            int sum = 0;
            int currK = 1;

            for(int num : nums){

                if(sum + num > mid){
                    sum = num;
                    currK++;
                }else{
                    sum += num;
                }
            }

            if(currK <= k){
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
    return low;
    }
}