package com.yawolart.array.searching.binarySearch;

public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9};
        int item = 4;
        doSearch(arr,item);
    }

    private static int doSearch(int[] arr, int item){
        int start = 0;
        int end = arr.length-1;
        int mid = -1;

        while(start<=end){
            //start+end -> may cause overflow if their value are very large
            //so don't use the following expression
            //mid = (start + end) / 2;

            //instead use this
            //end - start will never cause overflow;
            mid = start + ((end-start)/2);

            if(arr[mid]<item){
                start = mid+1;
            }else if(arr[mid]>item){
                end = mid - 1;
            }
            else{
                System.out.println("item found at index: " + mid);
                return mid;
            }
        }

        System.out.println("item not found");
        return -1;
    }
}
