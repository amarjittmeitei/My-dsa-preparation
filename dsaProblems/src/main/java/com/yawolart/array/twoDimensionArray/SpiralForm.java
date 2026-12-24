package com.yawolart.array.twoDimensionArray;

import java.util.ArrayList;
import java.util.List;

public class SpiralForm {
    public static void main(String[] args) {
        int[][] arr = {
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12}
        };
        List<Integer> spiral = spiralOrder(arr);
    }

    private static List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> arr = new ArrayList<>();
        int top = 0;
        int right = matrix[0].length - 1;
        int bottom = matrix.length - 1;
        int left = 0;

        while (left <= right && top <= bottom) {
            //top row
            for (int j = left; j <= right; j++) {
                arr.add(matrix[top][j]);
            }
            top++;

            //right column
            for (int i = top; i <= bottom; i++) {
                arr.add(matrix[i][right]);
            }
            right--;

            //bottom row
            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    arr.add(matrix[bottom][j]);
                }
                bottom--;
            }

            //left column
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    arr.add(matrix[i][left]);
                }
                left++;
            }

        }
        for(int i : arr){
            System.out.print(i + " ");
        }
        return arr;
    }
}
