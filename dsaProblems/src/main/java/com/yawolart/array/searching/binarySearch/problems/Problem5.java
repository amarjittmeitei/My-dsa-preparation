package com.yawolart.array.searching.binarySearch.problems;
/*
    PROBLEM STATEMENT: (t9)
        find the smallest element from a sorted rotated array
*/
public class Problem5 {
    public static void main(String[] args) {
        int[] arr = {8,10,2,4,6};
        //int[] arr = {4,6,8,10,1,2};
        System.out.println("the smallest element: " + doFind(arr));
    }

    private static int doFind(int[] arr){
        int start = 0;
        int end = arr.length-1;
        int mid;
        int smallest = 0;

        while(start<=end){
            mid = end+(start-end)/2;

            if(arr[0]<=arr[mid]){
                start = mid + 1;
            }else{
                smallest = mid;
                end = mid -1 ;
            }
        }

        return arr[smallest];
    }
}
