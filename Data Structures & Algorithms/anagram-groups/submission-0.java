class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>>ans=new ArrayList<>();
        HashMap<List<Integer>,List<String>>hm=new HashMap<>();
        
        for(String s:strs){
            Integer [] count = new Integer[26];
            Arrays.fill(count, 0);
            List<String>analogs=new ArrayList<String>();
            for(Character ch:s.toCharArray()){
                count[ch-'a']++;
            }
            List<Integer>countList=Arrays.asList(count);
            hm.computeIfAbsent(countList,k->new ArrayList<String>()).add(s);
        }
        
        return new ArrayList<>(hm.values());
    }
}
