class Solution {
    public int trap(int[] height) {
        int wt=0;
        int size=height.length;
        if(size==0){
            return 0;
        }
        int[]pmax=new int[size];
        int[]smax=new int[size];
        pmax[0]=height[0];
        for(int i=1;i<size;i++){
            pmax[i]=Math.max(height[i],pmax[i-1]);
        }
        smax[size-1]=height[size-1];
        for(int j=size-2;j>=0;j--){
            smax[j]=Math.max(height[j],smax[j+1]);
        }
        for(int k=0;k<size;k++){
            wt=wt+(Math.min(pmax[k],smax[k])-height[k]);
        }
        return wt;
    }
}
