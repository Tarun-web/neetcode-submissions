class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;

        // for rows
        int s = 0, e = n-1;
        int mid = s + (e-s)/2;

        while(s <= e){
            if(matrix[mid][0] == target){
                return true;
            }
            else if(target > matrix[mid][0]){
                // for columns
                if(!binarySearchOnCol(matrix, target, mid, n)){
                    s = mid+1;
                }
                else{
                    return true;
                }
            }
            else{
                e = mid-1;
            }
            mid = s+(e-s)/2;
        }
        return false;
    }

    public boolean binarySearchOnCol(int[][] matrix, int target, int row, int n){
        int s = 0, e = matrix[0].length-1;
        int mid = s+(e-s)/2;

        while(s <= e){
            if(matrix[row][mid] == target) return true;
            else if(matrix[row][mid] > target) e = mid-1;
            else s = mid+1;

            mid = s+(e-s)/2;
        }
        return false;
    }
}
