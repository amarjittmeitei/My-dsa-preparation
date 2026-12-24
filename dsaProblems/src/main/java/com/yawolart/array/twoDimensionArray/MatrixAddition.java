package com.yawolart.array.twoDimensionArray;

public class MatrixAddition {
    public static void main(String[] args) {
        int[][] matrixA = {
                {1,2,3},
                {2,5,5},
                {5,8,3},
                {3,5,2}
        };

        int[][] matrixB = {
                {5,8,3},
                {8,4,9},
                {3,7,5},
                {6,8,9}
        };

        System.out.println("The sum of matrix is " + matrixSum(matrixA,matrixB));
    }

    public static int matrixSum(int[][] matrixA, int[][] matrixB){
        if(matrixA.length != matrixB.length || matrixA[0].length != matrixB[0].length){
            System.out.println("These two matrices are not compatible for addition");
            return -1;
        }

        int[][] sumMatrix = new int[matrixA.length][matrixA[0].length];
        int sum = 0;


        for(int i = 0; i<matrixA.length; i++){
            for(int j = 0; j<matrixA[0].length; j++){
                sumMatrix[i][j] = matrixA[i][j] + matrixB[i][j];
                sum += sumMatrix[i][j];
            }
        }

        PrintMatrix.print(sumMatrix);
        return sum;
    }
}
