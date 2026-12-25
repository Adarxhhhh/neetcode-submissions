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
        int len1 = mid - l + 1;
        int len2 = r - mid;

        int [] lHalf = new int [len1];
        int [] rHalf = new int [len2];
        int idx = l;

        for(int i = 0; i < len1; i++){
            lHalf[i] = nums[idx++];
        }

        for(int i = 0; i < len2; i++){
            rHalf[i] = nums[idx++];
        }

        int idx1 = 0;
        int idx2 = 0;
        idx = l;

        while(idx1 < len1 || idx2 < len2){
            if(idx1 == len1){
                nums[idx++] = rHalf[idx2++];
            }else if(idx2 == len2){
                nums[idx++] = lHalf[idx1++];
            }else if(lHalf[idx1] <= rHalf[idx2]){
                nums[idx++] = lHalf[idx1++];
            }else{
                nums[idx++] = rHalf[idx2++];
            }
        }
    }
}