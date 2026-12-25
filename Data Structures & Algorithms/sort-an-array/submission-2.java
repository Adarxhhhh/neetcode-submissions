class Solution {
    public int[] sortArray(int[] nums) {
        int n = nums.length;

        mergeSort(nums, 0, n - 1);

        return nums;
    }

    public void mergeSort(int [] nums, int l, int r){
        if(l >= r){
            return;
        }

        int mid = l + (r - l)/2;

        mergeSort(nums, l, mid);
        mergeSort(nums, mid + 1, r);
        merge(nums, l, mid, r);
    }

    public void merge(int [] nums, int l, int mid, int r){
        int l1 = mid - l + 1;
        int l2 = r - mid;

        int [] lH = new int[l1];
        int [] rH = new int[l2];
        int idx = l;

        for(int i = 0; i < l1; i++){
            lH[i] = nums[idx++];
        }

        for(int i = 0; i < l2; i++){
            rH[i] = nums[idx++];
        }

        int idx1 = 0;
        int idx2 = 0;
        idx = l;

        while(idx1 < l1 || idx2 < l2){
            if(idx1 == l1){
                nums[idx++] = rH[idx2++];
            }else if(idx2 == l2){
                nums[idx++] = lH[idx1++];
            }else if(lH[idx1] <= rH[idx2]){
                nums[idx++] = lH[idx1++]; 
            }else{
                nums[idx++] = rH[idx2++];
            }
        }
    }
}