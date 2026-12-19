package com.yawolart.array.searching.binarySearch.problems;

/*
    Problem statement:
        Find the first and last position of target element in a sorted array
*/

public class Problem1 {
    public static void main(String[] args) {
        int[] arr = {1,1,3,3,3,3,3,3,3,3,1};
        int target = 3;
        int[] result = doSearch(arr,target);
        System.out.println("Found from index " + result[0] + " to " + result[1]);
    }

    private static int[] doSearch(int[] arr, int target){
        int start = 0;
        int end = arr.length-1;
        int first = -1;
        int last = -1;
        int mid;

        //first occurrence
        while(start<=end){
            mid = start + (end-start)/2;
            if(arr[mid] < target){
                start = mid +1;
            }else if(arr[mid] > target){
                end = mid-1;
            }else{
                first = mid;
                end = mid -1;
            }
        }

        //last occurrence
        start = 0;
        end = arr.length-1;
        while(start<=end){
            mid = start + (end-start)/2;

            if(arr[mid] < target){
                start = mid + 1;
            }else if(arr[mid] > target ){
                end = mid - 1;
            }else{
                last = mid;
                start = mid + 1;
            }
        }

        if(first == -1 && last == -1){
            System.out.println("The target not found");
        }

        return new int[]{first,last};
    }

}
