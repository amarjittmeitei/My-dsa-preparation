package com.yawolart.array.searching.binarySearch.problems;
/*
    PROBLEM STATEMENT:
        find a target element from sorted and rotated array;
*/
public class Problem6 {
    public static void main(String[] args) {
        //int[] arr = {4,5,6,7,0,1,2};
        int[] arr = {2,1};
        int target = 2;
        System.out.println("find at: " + doFindOptimized(arr,target));
    }

    private static int doFind(int[] nums, int target) {
        int start = 0;
        int end = nums.length-1;
        int mid;
        int largest = 0;

        while(start<=end){
            mid = start + (end-start)/2;
            if(nums[0]<=nums[mid]){
                largest = mid;
                start = mid +1;
            }else {
                end = mid -1;
            }
        }

        start = 0;
        end = nums.length-1;

        if(target>nums[0]){
            end = largest;
        }else if(target<nums[0]){
            start = (largest + 1)%nums.length;
        }else {
            return 0;
        }

        while(start<=end){
            mid = start + (end-start)/2;
            if(target > nums[mid]){
                start = mid + 1;
            }else if( target < nums[mid]){
                end = mid -1;
            }else {
                return mid;
            }
        }

        return -1;
    }
     private static int doFindOptimized(int[] nums, int target) {
         int start = 0;
         int end = nums.length-1;
         int mid;

         while(start<=end){
             mid = start + (end-start)/2;

             if(target == nums[mid]){
                 return mid;
             }
             //left sorted
             else if(nums[mid] >= nums[0]){
                 if(nums[0] < target && target < nums[mid]){
                     end = mid-1;
                 }else{
                     start = mid+1;
                 }
             }
             //right sorted
             else if(nums[0] > nums[mid]){
                 if(nums[mid] < target && target < nums[nums.length-1]){
                     start = mid + 1;
                 }else{
                     end = mid -1;
                 }
             }
         }

         return  -1;
     }
}
