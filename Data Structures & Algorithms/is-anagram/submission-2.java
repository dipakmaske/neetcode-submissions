class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
       HashMap<Character,Integer>hm=new HashMap<>();
       for(int i=0;i<s.length();i++){
        char y=s.charAt(i);
        int value = hm.getOrDefault(y,0);
        hm.put(y,value+1);
       }
       for(int i=0;i<t.length();i++){
        char x=t.charAt(i);
        if(hm.get(x)==null){
            return false;
        }else if(hm.get(x)==1){
            hm.remove(x);
        }else if(hm.get(x)>1){
            int value=hm.get(x);
            hm.put(x,value-1);
        }
       }
       return hm.isEmpty();
    }
}
