package com.yawolart.array.twoDimensionArray;

public class RotateMatrixBy180 {
    public static void main(String[] args) {
        int[][] arr = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        rotate(arr);
        PrintMatrix.print(arr);
    }

    private static void rotate(int[][] mat) {
        // code here
        //reverse column
        for(int j = 0; j<mat.length; j++){
            for(int i = 0; i<mat.length/2; i++){
                int temp = mat[i][j];
                mat[i][j] = mat[mat.length-1-i][j];
                mat[mat.length-1-i][j] = temp;
            }
        }

        //reverse row
        for(int i = 0; i<mat.length; i++){
            for(int j = 0; j<mat.length/2; j++){
                int temp = mat[i][j];
                mat[i][j] = mat[i][mat.length - 1 -j];
                mat[i][mat.length-1-j] = temp;
            }
        }
    }
}
