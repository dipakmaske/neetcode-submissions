class MinStack {
    int top=-1;
    int []stack;
    int []minStack;
    public MinStack() {
        stack=new int[30000];
        minStack=new int[30000];
    }
    
    public void push(int val) {
        stack[++top]=val;
        if(top==0){
            minStack[top]=val;
        }else{
            minStack[top]=Math.min(val,minStack[top-1]);
        }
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
        return minStack[top];
    }
}
