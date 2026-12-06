class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int size=nums.length;
        List<List<Integer>>list=new ArrayList<>();
        for(int i=0;i<size;i++){
            int target=-nums[i];
            int l=i+1;
            int r=size-1;
             if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            while(l<r){
                int sum=nums[l]+nums[r];
                if(sum<target){
                    l++;
                }else if(sum>target){
                    r--;
                }else if(sum==target){
                    list.add(new ArrayList<>(Arrays.asList(nums[i],nums[l],nums[r])));
                    l++;
                    r--;
                       // Skip duplicate left elements
                    while (l < r && nums[l] == nums[l - 1]) {
                        l++;
                    }

                    // Skip duplicate right elements
                    while (l < r && nums[r] == nums[r + 1]) {
                        r--;
                    }
                }
            }
        }
        return list;
    }
}
