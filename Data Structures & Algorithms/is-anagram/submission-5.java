class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
       HashMap<Character,Integer>hm=new HashMap<>();
       for(char ch:s.toCharArray()){
        hm.put(ch,hm.getOrDefault(ch,0)+1);
       }
       for(char ch:t.toCharArray()){
        Integer count=hm.get(ch);
        if(count==null){
            return false;
        }else if(count==1){
            hm.remove(ch);
        }else if(count>1){
            hm.put(ch,count-1);
        }
       }
       return hm.isEmpty();
    }
}
