class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int ans[]=new int[k];
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int num:nums){
            hm.put(num,hm.getOrDefault(num,0)+1);
        }
        List<Map.Entry<Integer,Integer>>list=new ArrayList<>(hm.entrySet());
        list.sort((a,b)->{
            if(!a.getValue().equals(b.getValue())){
                return b.getValue().compareTo(a.getValue());
            }
            return a.getKey().compareTo(b.getKey());
        });
        int i=0;
        while(k>0){
            ans[i]=list.get(i).getKey();
            i++;
            k--;
        }
        return ans;
    }
}
