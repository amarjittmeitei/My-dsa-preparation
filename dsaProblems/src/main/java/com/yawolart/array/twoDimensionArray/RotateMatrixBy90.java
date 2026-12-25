package com.yawolart.array.twoDimensionArray;

public class RotateMatrixBy90 {
    public static void main(String[] args) {
        int[][] arr = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        rotateOptimized(arr);
        PrintMatrix.print(arr);
    }

    //TC: O(N^2)
    //SC: O(N^2)
    private static void rotate(int[][] matrix) {
        if(matrix.length != matrix[0].length){
            System.out.println("The matrix should be square matrix");
            return;
        }
        int[][] ans = new int[matrix.length][matrix.length];

        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j< matrix.length; j++){
                ans[j][matrix.length-1-i] = matrix[i][j];
            }
        }

        //putting the ans to matrix so that it can pass by reference
        for(int i = 0; i< matrix.length; i++){
            for(int j = 0; j< matrix.length; j++){
                matrix[i][j] = ans[i][j];
            }
        }
    }

    //TC: O(N^2)
    //SC: O(1)
    private static void rotateOptimized(int[][] matrix) {
        //transpose the matrix
        for(int i = 1; i<matrix.length; i++){
            for(int j = 0; j<i; j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        //reverse the row
        for(int i = 0; i<matrix.length; i++){
            for(int j = 0; j<matrix.length/2; j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[i][matrix.length-1-j];
                matrix[i][matrix.length-1-j] = temp;
            }
        }
    }
}
