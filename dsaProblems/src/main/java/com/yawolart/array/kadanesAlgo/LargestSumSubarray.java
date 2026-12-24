package com.yawolart.array.kadanesAlgo;
/*
        Kadane's algorithm used hare
*/
public class LargestSumSubarray {
    public static void main(String[] args) {
        int[] arr = {4,-6,2,8};
        System.out.println("The maximum sum is " + findSumOptimized(arr));
    }

    //TC: O(N^2)
    private static int findSum(int[] arr) {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            int prefixSum = 0;
            for (int j = i; j < arr.length; j++) {
                prefixSum += arr[j];
                if(prefixSum>max){
                    max = prefixSum;
                }
            }
        }
        return max;
    }

    //Kadane's algorithm
    //TC: O(N)
    private static int findSumOptimized(int[] arr) {
        int max = Integer.MIN_VALUE;
        int prefix = 0;
        for(int i = 0; i<arr.length; i++){
            prefix+=arr[i];

            if(prefix > max){
                max = prefix;
            }

            //
            if(prefix<0){
                prefix = 0;
            }
        }
        return max;
    }

}
