class MinStack {
    int top=-1;
    int []stack;
    public MinStack() {
        stack=new int[30000];
    }
    
    public void push(int val) {
        stack[++top]=val;
    }
    
    public void pop() {
        if(stack.length==0){
            return;
        }
        top--;
    }
    
    public int top() {
        if(stack.length==0){
            return 0;
        }
        return stack[top];
    }
    
    public int getMin() {
        if(stack.length==0){
            return 0;
        }
        int min=Integer.MAX_VALUE;
        for(int i=0;i<=top;i++){
            min=Math.min(min,stack[i]);
        }
        return min;
    }
}
