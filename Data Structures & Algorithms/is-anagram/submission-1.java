class Solution {
    public boolean isAnagram(String s, String t) {
       HashMap<Character,Integer>hm=new HashMap<>();
       for(int i=0;i<s.length();i++){
        int value = hm.getOrDefault(s.charAt(i),0);
        hm.put(s.charAt(i),value+1);
       }
       for(int i=0;i<t.length();i++){
        if(hm.get(t.charAt(i))==null){
            return false;
        }else if(hm.get(t.charAt(i))==1){
            hm.remove(t.charAt(i));
        }else if(hm.get(t.charAt(i))>1){
            int value=hm.get(t.charAt(i));
            hm.put(t.charAt(i),value-1);
        }
       }
       if(hm.size()==0){
        return true;
       }
       return false;
    }
}
