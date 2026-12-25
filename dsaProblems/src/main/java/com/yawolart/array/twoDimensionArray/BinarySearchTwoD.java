package com.yawolart.array.twoDimensionArray;

//search on a 2d array that are row wise sorted

public class BinarySearchTwoD {
    public static void main(String[] args) {
        int[][] arr = {
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12},
                {13,14,15,16}
        };
        int target = 28;
        System.out.println("Dp the target found: " + doSearch(arr,target));
    }
    private static boolean doSearch(int[][] matrix, int target) {
        //finding row position from column 0
        int posRow = 0;
        int start = 0;
        int end = matrix.length-1;
        int mid;
        while(start<=end){
            mid = start+(end-start)/2;
            if(target >= matrix[mid][matrix[0].length-1] && target <= matrix[mid][0]){
                end = mid-1;
            }else if(matrix[mid][matrix[0].length-1]<target){
                start = mid + 1;
            }else{
                posRow = mid;
                break;
            }
        }

        //now searching on the found row;
        start = 0;
        end = matrix[0].length-1;
        while(start<=end){
            mid = start+(end-start)/2;
            if(matrix[posRow][mid] > target){
                end = mid - 1;
            }else if(matrix[posRow][mid] < target){
                start = mid + 1;
            }else{
                return true;
            }
        }

        return false;
    }
}
