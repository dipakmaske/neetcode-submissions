class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        int size = position.length;
        
        double [] stack=new double[size];
        int top=-1;
        for (int i = 0; i < size; i++) {
            hm.put(position[i], speed[i]);
        }
        Arrays.sort(position);

        for(int i=size-1;i>=0;i--){
            int distance=target-position[i];
            double time = (double) distance/hm.get(position[i]);
            //System.out.print(time);
            if(top==-1 || stack[top]<time){
                stack[++top]=time;
            }
        }
        return top+1;
    }
}
