class Solution {
    public int maxProfit(int[] prices) {
        int l=0;
        int r=1;
        int max=0;
        while(r<prices.length){
            int difference=prices[r]-prices[l];
            if(difference<0){
                l=r;
            }else if(difference>0){
                max=Math.max(max,difference);
            }
            r++;
        }
        return max;
    }
}
