class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }
        Integer[] count1 = new Integer[26];
        Arrays.fill(count1, 0);
        for (int i = 0; i < s1.length(); i++) {
            count1[s1.charAt(i) - 'a']++;
        }
        for (int i = 0; i <= s2.length()-s1.length(); i++) {
                Integer[] count2 = new Integer[26];
                Arrays.fill(count2, 0);
                String str = s2.substring(i, i+s1.length());
                for (int k = 0; k < str.length(); k++) {
                    count2[str.charAt(k) - 'a']++;
                }
                if (Arrays.equals(count1,count2)) {
                    return true;
                }
            }
        return false;
    }
}
