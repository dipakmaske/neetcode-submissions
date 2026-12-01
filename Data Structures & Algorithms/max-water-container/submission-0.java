class Solution {
    public int maxArea(int[] heights) {
        int length=heights.length;
        int i=0;
        int j=length-1;
        int max=Integer.MIN_VALUE;
        while(i<j){
            int cap=Math.min(heights[i],heights[j])*(j-i);
            if(cap>max){
                max=cap;
            }
            if(heights[i]<heights[j]){
                i++;
            }else{
                j--;
            }
        }
        return max;        
    }
}
