package com.yawolart.array.searching.binarySearch.problems;
/*
 Problem statement:
    find the insert position of a target element from a sorted
    array with distinct elements. If an exact match found of the target then
    return its index else return a position to insert the element so that
    the array stay sorted

*/
public class Problem2 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,8,10,14,16,18};
        int target = 19;
        System.out.println("the target should be inserted at " +
                doDFind(arr,target));
    }

    //tc: O(log n)
    private static int doDFind(int[] arr, int target){
        int start = 0;
        int end = arr.length-1;
        int mid = -1;
        int pos = arr.length;

        while(start <= end){
            mid = start + (end-start)/2;
            if(arr[mid] < target){
                start = mid+1;
            }else if(arr[mid] > target){
                end = mid - 1;
                pos = mid;
            }else {
                System.out.println("Exact match found!");
                return mid;
            }
        }
        return  pos;
    }

}

