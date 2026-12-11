class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] stack = new int[n];
        int top = -1;
        int max = 0;

        for (int i = 0; i <= n; i++) {
            int current = (i == n) ? 0 : heights[i];

            while (top != -1 &&
                   heights[stack[top]] > current) {

                int height = heights[stack[top--]];

                int width = (top == -1)
                            ? i
                            : i - stack[top] - 1;

                max = Math.max(max, height * width);
            }

            if (i < n) {
                stack[++top] = i;
            }
        }

        return max;
    }
}