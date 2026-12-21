package com.yawolart.array.searching.binarySearch.problems;

/*
    PROBLEM STATEMENT:
        The peak element index from a mountain array
*/

public class Problem4 {
    public static void main(String[] args) {
        //int[] arr = {2,4,6,8,10,11,8,4};
        //int[] arr = {3,5,3,2,0};
        int[] arr = {8,10,2,4,6};
        findPeak(arr);
    }

    private static int findPeak(int[] arr){
        int start = 0;
        int end = arr.length-1;
        int mid;

        while(start<=end){
            //mid = start + (end-start)/2;
            mid = end + (start-end)/2;
            if(arr[mid - 1] < arr[mid] && arr[mid] < arr[mid+1]){
                start = mid + 1;
            }else if(arr[mid-1] > arr[mid] && arr[mid] > arr[mid+1]){
                end = mid -1;
            }else{
                System.out.println("peak element: " + arr[mid]);
                return mid;
            }
        }

        return -1;
    }

}
