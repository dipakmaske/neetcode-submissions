class Solution {
    public int longestConsecutive(int[] nums) {
        int maxCount=1;
        if(nums.length==0){
            return 0;
        }
        HashSet<Integer>hs=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            hs.add(nums[i]);
        }
        for(int num:hs){
            if(!hs.contains(num-1)){
                int count=1;
                int current=num;
                while(hs.contains(current+1)){
                    count++;
                    current++;
                }
                maxCount=Math.max(maxCount,count);
            }
        }
        return maxCount;
    }
}
