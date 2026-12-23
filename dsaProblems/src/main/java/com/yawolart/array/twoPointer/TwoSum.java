package com.yawolart.array.twoPointer;

public class TwoSum {
    public static void main(String[] args) {
        int[] numbers = {2,7,11,15,27};
        int target = 22;
//        int[] numbers = {-1,0};//
//        int target = -1;

        System.out.print("the two element is on ");
        int[] ans = findSumOptimized2(numbers,target);
        System.out.println(ans[0] + " and " + ans[1]);
    }

    //TC: O(N^2)
    private static int[] findSum(int[] numbers, int target) {

        for(int i = 0;i<numbers.length;i++){
            for(int j = i+1; j<numbers.length;j++){
                if(numbers[i] + numbers[j] == target){
                    return new int[] {i,j};
                }
            }
        }
        return new int[] {-1,-1};
    }

    //TC: O(NLogN)
    private static int[] findSumOptimized1(int[] numbers, int target) {
        for(int i = 0;i<numbers.length;i++){

            int start = i+1;
            int end = numbers.length-1;
            int mid;

            while(start<=end){
                mid = start + (end-start)/2;
                if(numbers[mid] == target - numbers[i]){
                    return new int[]{i+1,mid+1};
                }else if(numbers[mid] > target - numbers[i]){
                    end = mid - 1;
                }else{
                    start = mid + 1;
                }
            }

        }
        return new int[]{-1,-1};
    }

    //Concept of two pointer apply here
    //TC: O(N)
    private static int[] findSumOptimized2(int[] numbers, int target) {
        int start = 0;
        int end = numbers.length-1;

        while(start < end){
            //numbers[start] + numbers[end] == target -> may cause int overflow
            if(numbers[start] == target - numbers[end]){
                return new int[]{start,end};
            }else if(numbers[start] < target - numbers[end]){
                start++;
            }else{
                end--;
            }
        }

        return new int[]{-1,-1};
    }

}
