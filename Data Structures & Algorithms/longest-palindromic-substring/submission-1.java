class Solution {
    public String longestPalindrome(String s) {
        if(s.length() == 1) return s;

        String res = "";

        for(int i = 0; i < s.length() - 1; i++){
            String str1 = findPalindrome(s, i, i + 1);
            String str2 = findPalindrome(s, i, i);

            if(str1.length() > res.length()){
                res = str1;
            }

            if(str2.length() > res.length()){
                res = str2;
            }
        }

    return res;
    }

    public String findPalindrome(String s, int l, int r){
        while(l >= 0 && r < s.length()){
            if(s.charAt(l) != s.charAt(r)){
                break;
            }else{
                l--;
                r++;
            }
        }

        return s.substring(l + 1, r);
    }
}
