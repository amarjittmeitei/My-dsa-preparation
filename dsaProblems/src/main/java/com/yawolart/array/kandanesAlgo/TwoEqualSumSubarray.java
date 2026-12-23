package com.yawolart.array.kandanesAlgo;
/*
       TO FIND: Can the array divide into two subarray that have equal sum
*/


public class TwoEqualSumSubarray {
    public static void main(String[] args) {
        int[] arr = {3,4,-2,5,8,20,-10,8};
        //int[] arr = {1,2,1,2};
        System.out.println("We can divide the array into two equal sum subarray: " +
                canPartition(arr));
    }
    private static boolean canPartition(int[] nums) {
        int totalSum = 0;
        for(int i : nums){
            totalSum += i;
        }

        int prefixSum = nums[0];
        for(int i = 1; i<nums.length; i++){
            if(prefixSum == totalSum - prefixSum){
                return true;
            }
            prefixSum += nums[i];
        }

        return false;
    }
}
