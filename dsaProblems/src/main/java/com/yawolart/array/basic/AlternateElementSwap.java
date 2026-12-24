package com.yawolart.array.basic;

public class AlternateElementSwap {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        doSwap(arr);
        System.out.print("After swap: ");
        for(int i : arr){
            System.out.print(i + " " );
        }
    }

    private static void doSwap(int[] arr){
        for(int i = 1; i<arr.length; i += 2){
            int temp = arr[i];
            arr[i] = arr[i-1];
            arr[i-1] = temp;
        }
    }
}
