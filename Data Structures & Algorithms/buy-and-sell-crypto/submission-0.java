class Solution {
    public int maxProfit(int[] prices) {
        int l=0;
        int r=1;
        int max=0;
        while(l<r && r<prices.length){
            int difference=prices[r]-prices[l];
            if(difference<0){
                l=r;
                r++;
            }else if(difference>0){
                r++;
                max=Math.max(max,difference);
            }else{
                r++;
            }
        }
        return max;
    }
}
