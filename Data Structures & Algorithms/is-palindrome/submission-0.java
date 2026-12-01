class Solution {
    public boolean isPalindrome(String s) {
        String raw=s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        char[]ch=raw.toCharArray();
        int size=ch.length;
        for(int i=0;i<size/2;i++){
            if(ch[i]!=ch[size-i-1]){
                return false;
            }
        }
        return true;
    }
}
