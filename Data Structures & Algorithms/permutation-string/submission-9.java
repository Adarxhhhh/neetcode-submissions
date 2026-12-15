class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int l = 0;
        int r = s1.length() - 1;

        int [] arr1 = new int[26];
        
        for(char c : s1.toCharArray()){
            arr1[c - 'a']++;
        }

        while(r < s2.length()){
            if(isEqual(arr1, s2.substring(l, r + 1))) return true;

            l++;
            r++;
        }

    return false;
    }

    public boolean isEqual(int [] arr, String str){
        int [] arr2 = new int[26];
        for(char c : str.toCharArray()){
            arr2[c - 'a']++;
        }

        for(int i = 0; i < 26; i++){
            if(arr[i] != arr2[i]){
                return false;
            }
        }

    return true;
    }
}
