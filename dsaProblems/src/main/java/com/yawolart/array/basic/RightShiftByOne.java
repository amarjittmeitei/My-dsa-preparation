package com.yawolart.array.basic;

public class RightShiftByOne {
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        doRightShiftByOne(arr);
        System.out.print("After right shift by one: ");
        for(int i : arr){
            System.out.print(i + " ");
        }
    }

    private static void doRightShiftByOne(int[] arr){
        int i = arr.length-2;
        int last = arr[arr.length-1];
        while(i>=0){
            arr[i+1] = arr[i];
            i--;
        }
        arr[0] = last;
    }
}

