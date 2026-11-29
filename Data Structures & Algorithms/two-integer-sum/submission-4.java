class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            hm.put(nums[i],i);
        }
        for(int i=0;i<nums.length;i++){
            if(hm.containsKey(target-nums[i])){
                int min=Math.min(i,hm.get(target-nums[i]));
                int max=Math.max(i,hm.get(target-nums[i]));
                if(min==max){
                    continue;
                }
                return new int[]{min,max};
            }
        }
        return new int[2];
    }
}
