class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
      int m=matrix.length-1; //rows
      int n=matrix[0].length-1; //columns
      int target_row=0;
      for(int i=0;i<=m;i++){
        if(matrix[i][0]<=target){
            target_row=Math.max(i,target_row);
        }
      }
      int l=0;
      int r=n;
      while(l<=r){
        int mid=(l+r)/2;
        int value=matrix[target_row][mid];
        if(value==target){
            return true;
        }else if(value<target){
            l=mid+1;
        }else{
            r=mid-1;
        }
      }
      return false;
    }
}
