package com.yawolart.array.kadanesAlgo;

public class MaxDiffOfTwoElement {
    public static void main(String[] args) {
        int[] arr = {9,5,8,12,2,3,7,4};
        System.out.println("Max sum is " + findDiff(arr));
    }

    //brute force
    //TC: O(N^2)
    private static int findDiff(int[] arr){
        int max = Integer.MIN_VALUE;
        int indexA = -1;
        int indexB = -1;
        for(int i = 0; i<arr.length; i++){
            for(int j = i+1; j<arr.length; j++){
                if(arr[i] - arr[j] > max){
                    indexA = i;
                    indexB = j;
                    max = arr[i] - arr[j];
                }
            }
        }
        System.out.println("Two elements are " + arr[indexA] + " and " + arr[indexB]);
        return max;
    }
    //do optimized
}
