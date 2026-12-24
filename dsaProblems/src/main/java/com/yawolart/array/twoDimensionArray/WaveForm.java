package com.yawolart.array.twoDimensionArray;
/*
    TO DO: Print the matrix in wave form

    Example:
    Input:-
        1   2   3   4
        5   6   7   8
        9   10  11  12
    Output:-
        1, 5, 9, 10, 6, 2, 3, 7, 11, 12, 8, 4
*/      

public class WaveForm {
    public static void main(String[] args) {
        int[][] arr = {
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12}
        };
        doPrint(arr);
    }

    private static void doPrint(int[][] arr){
        for(int i = 0; i<arr[0].length; i++){
            if(i%2 == 0){
                for(int j = 0; j< arr.length; j++){
                    System.out.print(arr[j][i] + " ");
                }
            }else{
                for(int j = arr.length-1; j>=0; j--){
                    System.out.print(arr[j][i] + " ");
                }
            }
        }
        System.out.println();
    }
}
