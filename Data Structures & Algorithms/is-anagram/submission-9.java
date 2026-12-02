class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        HashMap<Character,Integer>hm=new HashMap<>();
        for(char ch:s.toCharArray()){
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        for(char cht:t.toCharArray()){
            Integer frequency=hm.get(cht);
            if(frequency==null){
                return false;
            }else if(frequency>1){
                hm.put(cht,frequency-1);
            }else if(frequency==1){
                hm.remove(cht);
            }
        }
        return true;
    }
}
