class Solution {
    public boolean isValid(String s) {
        if(s.isEmpty()|| s.length()%2!=0){
            return false;
        }
        if(s.charAt(0)==']'||s.charAt(0)=='}'||s.charAt(0)==')'){
            return false;
        }
        int top=-1;
        char stack[]=new char[s.length()];
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('||s.charAt(i)=='['||s.charAt(i)=='{'){
                stack[++top]=s.charAt(i);
            }else if(top==-1){
                return false;
            }else if(s.charAt(i)==')' &&stack[top]=='('){
                top--;
            }else if(s.charAt(i)==']' &&stack[top]=='['){
                top--;
            }else if(s.charAt(i)=='}' &&stack[top]=='{'){
                top--;
            }else{
                return false;
            }
        }
        if(top==-1){
            return true;
        }
        return false;
    }
}
