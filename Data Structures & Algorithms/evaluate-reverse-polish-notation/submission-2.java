class Solution {
    public int evalRPN(String[] tokens) {
        int[] stack = new int[tokens.length];
        int top = -1;
        for (int i = 0; i < tokens.length; i++) {
            String str = tokens[i];
            if (str.matches("-?\\d+")) {
                stack[++top] = Integer.parseInt(str);
            } else if (str.equals("+")) {
                int a = stack[top--];
                int b = stack[top--];
                stack[++top] = b + a;
            } else if (str.equals("-")) {
                int a = stack[top--];
                int b = stack[top--];
                stack[++top] = b - a;
            } else if (str.equals("*")) {
                int a = stack[top--];
                int b = stack[top--];
                stack[++top] = b * a;
            } else if (str.equals("/")) {
                int a = stack[top--];
                int b = stack[top--];
                stack[++top] = b / a;
            }
        }
        return stack[top];
    }
}
