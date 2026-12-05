class Solution {
    public int[] productExceptSelf(int[] nums) {
        int size=nums.length;
        int[]prefix=new int[size];
        int[]suffix=new int[size];
        prefix[0]=nums[0];
        for(int i=1;i<size;i++){
            prefix[i]=nums[i]*prefix[i-1];
        }
        suffix[size-1]=nums[size-1];
        for(int i=size-2;i>=0;i--){
            suffix[i]=nums[i]*suffix[i+1];
        }
        int []ans=new int[size];
        for(int i=0;i<size;i++){
            if(i==0){
                ans[i]=suffix[i+1];
            }else if(i==size-1){
                ans[i]=prefix[i-1];
            }else{
                ans[i]=prefix[i-1]*suffix[i+1];
            }
        }
        return ans;
    }
}  
