class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = 0;
        int r = 0;
        int maxLen = 0;
        Set<Character> seen = new HashSet<>();

        while(r < s.length()){
            char curr = s.charAt(r);

            while(l <= r && seen.contains(curr)){
                seen.remove(s.charAt(l));
                l++;
            }

            maxLen = Math.max(maxLen, r - l + 1);
            seen.add(curr);
            r++;
        }

    return maxLen;
    }
}
