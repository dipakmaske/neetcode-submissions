class Solution {
    public int search(int[] nums, int target) {
        

        int l=0;
        int r=nums.length-1;
        while(l<=r){
            int index=(l+r)/2;
            int value=nums[index];
            if(value==target){
                return index;
            }
            if(value<target){
                l=index+1;
            }else{
                r=index-1;
            }
        }
        return -1;
    }
}
