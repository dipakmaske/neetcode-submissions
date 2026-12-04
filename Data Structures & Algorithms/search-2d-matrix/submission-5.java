class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int l=0;
        int m=matrix.length;
        int n=matrix[0].length;
        int r=m*n-1;
        while(l<=r){
            int mid=(l+r)/2;
            int row=mid/n;
            int column=mid%n;
            if(matrix[row][column]==target){
                return true;
            }else if(matrix[row][column]>target){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
    return false;
    }
}
