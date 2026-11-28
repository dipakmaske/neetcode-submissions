class Solution {
    public boolean hasDuplicate(int[] nums) {
        for(int i=1;i<nums.length;i++){
            for(int j=0;j<nums.length;j++){
                if(i!=j && nums[i]==nums[j]){
                    return true;
                }
            }
        }
        return false;
        
    }
}