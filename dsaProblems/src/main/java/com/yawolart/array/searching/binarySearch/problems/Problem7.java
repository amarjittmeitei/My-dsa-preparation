package com.yawolart.array.searching.binarySearch.problems;

/*
    PROBLEM STATEMENT:
        find the kth missing positive integer from a sorted array

    HINTS: Use search and inset position in sorted array problem2
*/

public class Problem7 {
    public static void main(String[] args) {
        int[] arr = {2,3,4,7,11,13};
        int k = 5;
        System.out.println(doFind(arr,k));
    }

    private static int doFind(int[] arr, int k){
        int start = 0;
        int end = arr.length-1;
        int mid;
        int pos = arr.length;

        while (start <= end){
            mid = start + (end - start)/2;

            if(arr[mid]-mid-1 < k){
                start = mid + 1;
            }else if(arr[mid] - mid - 1 >= k){
                pos = mid;
                end = mid -1;
            }
        }



        System.out.println("pos: " + pos);
        return pos+k;
    }

}
