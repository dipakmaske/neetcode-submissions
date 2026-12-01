class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0){
            return 0;
        }
        Arrays.sort(nums);
        int count=1;
        int maxCount=1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]==nums[i-1]){
                continue;
            }
            if(nums[i]-1==nums[i-1]){
                System.out.print(count);
                count=count+1;
            }else if(nums[i]-1!=nums[i-1]){
                count=1;
            }
            if(count>maxCount){
                maxCount=count;
            }
        }
        return maxCount;
    }
}
