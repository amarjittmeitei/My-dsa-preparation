package com.yawolart.array.searching.binarySearch.problems;
/*
    PROBLEM STATEMENT:
        find a target element from sorted and rotated array;
*/
public class Problem6 {
    public static void main(String[] args) {
        //int[] arr = {4,5,6,7,0,1,2};
        int[] arr = {2,1};
        int target = 1;
        System.out.println("find at: " + doFind(arr,target));
    }

    private static int doFind(int[] arr , int target){
        int start = 0;
        int end = arr.length-1;
        int mid;
        int largest = 0;

        while(start<=end){
            mid = start + (end-start)/2;
            if(arr[0]<=arr[mid]){
                largest = mid;
                start = mid +1;
            }else {
                end = mid -1;
            }
        }

        start = 0;
        end = arr.length-1;

        if(target>arr[0]){
            end = largest;
        }else if(target<arr[0]){
            start = (largest + 1)%arr.length;
        }else {
            return 0;
        }

        while(start<=end){
            mid = start + (end-start)/2;
            if(target > arr[mid]){
                start = mid + 1;
            }else if( target < arr[mid]){
                end = mid -1;
            }else {
                return mid;
            }
        }

        return -1;
    }
}
