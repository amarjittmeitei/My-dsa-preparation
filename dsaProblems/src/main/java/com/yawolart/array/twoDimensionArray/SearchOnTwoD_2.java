package com.yawolart.array.twoDimensionArray;

//search on a matrix that are sort row wise and column wise separately

public class SearchOnTwoD_2 {
    public static void main(String[] args) {
        int[][] arr = {
                {4,  8,   15,  25,  60},
                {18, 22,  26,  42,  80},
                {36, 40,  45,  68,  104},
                {48, 50,  72,  83,  130},
                {70, 99,  114, 128, 170}
        };
        int target = 50;

        System.out.println("Do the target found: " + searchMatrix(arr,target));
    }

    //TC: O(m+n)
    private static boolean searchMatrix(int[][] matrix, int target) {

        int i = 0;
        int j = matrix[0].length - 1;

        while(i<=matrix.length-1 && j>=0){
            if(matrix[i][j] > target){
                j--;
            }else if(matrix[i][j] < target){
                i++;
            }else{
                return true;
            }
        }

        return false;
    }
}
