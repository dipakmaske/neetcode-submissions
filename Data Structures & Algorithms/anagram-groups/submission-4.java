class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<List<Integer>, List<String>> hm = new HashMap<>();
        List<List<String>> ans = new ArrayList<>();
        for (int i = 0; i < strs.length; i++) {
            Integer[] count = new Integer[26];
            for (int k = 0; k < count.length; k++) {
                count[k] = 0;
            }
            String str = strs[i];
            for (int j = 0; j < str.length(); j++) {
                count[str.charAt(j) - 'a']++;
            }
            List<Integer> countList = Arrays.asList(count);
            if (!hm.containsKey(countList)) {
                hm.put(countList, new ArrayList<>());
            }

            hm.get(countList).add(str);
        }
        hm.forEach((key, value) -> { ans.add(value); });
        return ans;
    }
}
