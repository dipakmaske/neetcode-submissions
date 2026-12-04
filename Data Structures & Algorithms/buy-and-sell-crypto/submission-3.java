class Solution {
    public int maxProfit(int[] prices) {
        int size=prices.length;
        int l=0;int r=1;
        int max=0;
        while(r<size){
            int profit=prices[r]-prices[l];
            if(profit<0){
                l=r;
            }else if(profit>0){
            max=Math.max(max,profit);
            }
            r++;
        }
        return max;
    }
}
