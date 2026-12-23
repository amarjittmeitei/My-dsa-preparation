package com.yawolart.array.twoPointer;
/*
    INPUT: {1,0,1,0,1,0,1,0}
    EXP. OUTPUT: {0,0,0,0,1,1,1,1}
*/

public class SegregateZeroAndOne {
    public static void main(String[] args) {
        int[] arr = {1,0,1,0,1,0,1,0};
        doSegregate(arr);
        System.out.println("the segregated array: ");
        for(int i : arr){
            System.out.print(i + " ");
        }
    }

    private static int[] doSegregate(int[] arr){
        int start = 0;
        int end = arr.length-1;

        while(start<end){
            if(arr[start] == 0){
                start ++;
            }else if(arr[start] != 0 && arr[end] == 1){
                end --;
            }else{
                int temp = arr[start];
                arr[start] = arr[end];
                arr[end] = temp;

                start++;
                end--;
            }
        }
        return arr;
    }

}
