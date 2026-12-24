package com.yawolart.array.twoDimensionArray;
/*
    TO FIND: The transpose of a matrix

    Example:
    Input:-
        1   2   3
        4   5   6
        7   8   9
    Output:-
        1   4   7
        2   5   8
        3   6   9
*/
public class TransposeMatrix {
    public static void main(String[] args) {
        int[][] arr = {
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12},
                {13,14,15,16}

        };
        findTranspose(arr);
        PrintMatrix.print(arr);

    }

    private static int[][] findTranspose(int[][] arr){
        if(arr.length != arr[0].length){
            System.out.println("The matrix need to be a square matrix");
            return arr;
        }
        for(int i = 1; i< arr.length; i++){
            for(int j = 0; j<i; j++){
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }

        return arr;
    }
}
