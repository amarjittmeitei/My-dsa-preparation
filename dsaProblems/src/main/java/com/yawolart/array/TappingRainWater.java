package com.yawolart.array;

public class TappingRainWater {
    public static void main(String[] args) {
        int[] arr = {4,2,0,5,2,6,2,3};
        System.out.println("The amount of stored water is " +findWater(arr)+ " units.");
    }
    private static int findWater(int[] arr){
        int water = 0;
        int max = 0;
        for(int i = 0; i<arr.length; i++){
            if(arr[i] > arr[max]){
                max = i;
            }
        }

        int leftMax = 0;
        for(int i = 0; i<max; i++){
            water += Math.max(0,leftMax-arr[i]);
            leftMax = Math.max(leftMax,arr[i]);
        }

        int rightMax = 0;
        for(int i = arr.length-1; i>max; i--){
            water += Math.max(0,rightMax-arr[i]);
            rightMax = Math.max(rightMax,arr[i]);
        }

        return water;
    }

}
