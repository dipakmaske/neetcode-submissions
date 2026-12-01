class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0){
            return 0;
        }
        TreeSet<Integer>ts=new TreeSet<>();
        List<Integer>os=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            ts.add(nums[i]);
        }
        int count=1;
        int maxCount=1;
        int previous=ts.first();
        for(int num:ts){
            if(num-1==previous){
                count++;
            }else{
                count=1;
            }
            if(count>maxCount){
                maxCount=count;
            }
            previous=num;
        }
        return maxCount;
    }
}
