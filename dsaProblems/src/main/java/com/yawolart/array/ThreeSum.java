package com.yawolart.array;

public class ThreeSum {
    public static void main(String[] args) {
        int[] arr= {56, 1, 16, 8, 7, 65, 2, 67};
        int target = 68;
        System.out.println("Does is have the triplet sum? Ans: " +
                hasTripletSum(arr,target));
    }

    //TC: O(N^2), SC: O(1)
    private static boolean hasTripletSum(int[] arr, int target) {
        // code Here

        for(int i = 0; i<arr.length-1; i++){
            for(int j = 0; j<arr.length-i-1; j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j+1];
                    arr[j+1] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        for(int i = 0; i<arr.length-2; i++){
            int start = i+1;
            int end = arr.length-1;
            int subTarget = target - arr[i];

            while(start<end){
                if(arr[start] > subTarget - arr[end]){
                    end--;
                }else if(arr[start] < subTarget - arr[end]){
                    start++;
                }else{
                    return true;
                }
            }
        }
        return false;
    }
}
