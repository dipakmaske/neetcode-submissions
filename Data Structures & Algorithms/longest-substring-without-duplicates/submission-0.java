class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max = 1;
        if(s.isEmpty()){
            return 0;
        }
        for (int i = 0; i < s.length(); i++) {
            int j = i + 1;
            HashSet<Character> hs = new HashSet<>();
            hs.add(s.charAt(i));
            while (j < s.length() && hs.add(s.charAt(j))) {
                max = Math.max(hs.size(), max);
                j++;
            }
        }
        return max;
    }
}
