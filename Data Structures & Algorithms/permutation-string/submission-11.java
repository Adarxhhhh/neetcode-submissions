class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()) return false;
        int [] arr1 = new int[26];

        for(char c : s1.toCharArray()){
            arr1[c - 'a']++;
        }

        int l = 0;
        int r = s1.length() - 1;

        while(r < s2.length()){
            if(isSame(arr1, s2.substring(l, r + 1))){
                return true;
            }

            l++;
            r++;
        }

    return false;
    }

    public boolean isSame(int [] arr1, String str){
        int [] arr2 = new int[26];

        for(char c : str.toCharArray()){
            arr2[c - 'a']++;
        }

        for(int i = 0; i < 26; i++){
            if(arr1[i] != arr2[i]){
                return false;
            }
        }
    return true;
    }
}
