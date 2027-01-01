class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length-1;
        int inrow = 0;
        int incol = n;
        while(incol>=0 && inrow>=0){
            int pivot = matrix[inrow][incol];
            if(pivot==target){
                return true;
            } else if(pivot<target){
                inrow++;
            } else {
                incol--;
            }
        }
        return false;
    }
}
