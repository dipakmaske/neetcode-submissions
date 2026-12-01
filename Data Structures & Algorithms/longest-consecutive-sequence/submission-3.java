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
        for(int num:ts){
            os.add(num);
        }
        int count=1;
        int maxCount=1;
        for(int i=1;i<os.size();i++){
            if(os.get(i)-1==os.get(i-1)){
                count++;
            }else{
                count=1;
            }
            if(count>maxCount){
                maxCount=count;
            }
        }
        return maxCount;
    }
}
