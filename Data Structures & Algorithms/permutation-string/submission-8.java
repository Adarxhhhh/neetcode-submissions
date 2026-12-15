class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()) return false;

        int l = 0;
        int r = s1.length() - 1;

        int [] arr1 = new int[26];
        int [] arr2 = new int[26];

        for(int i = 0; i <= r; i++){
            arr1[s1.charAt(i) - 'a']++;
            arr2[s2.charAt(i) - 'a']++;
        }

        while(r < s2.length()){
            if(isEqual(arr1, arr2)) return true;

            arr2[s2.charAt(l) - 'a']--;
            l++;
            r++;

            if(r < s2.length()){
                arr2[s2.charAt(r) - 'a']++;
            }
        }
    return false;
    }

    public boolean isEqual(int [] arr1, int [] arr2){
        for(int i = 0; i < 26; i++){
            if(arr1[i] != arr2[i]){
                return false;
            }
        }
    return true;
    }
}
