package com.yawolart.array.sorting;

public class BubbleSort {
    public static void main(String[] args) {
        int[] arr = {7,4,8,5,3};
        //int[] arr = {1,2,3,4,5}; // best case
        System.out.print("The array: ");
        for(int i : arr){
            System.out.print(i + " ");
        }
        System.out.println();
        doSortOptimized(arr);
        System.out.print("Sorted array: ");
        for(int i : arr){
            System.out.print(i + " ");
        }
    }

    //TC: best,worse,avg case = O(N^2)
    private static int[] doSort(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        return arr;
    }

    //TC: avg, worse case = O(N^2)
    //    best case = O(N)
    private static int[] doSortOptimized(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            // if there is no swap the array is already sorted
            boolean swap = false;
            for (int j = 0; j < arr.length - i - 1; j++) {
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swap = true;
                }
                System.out.println("i: "+i);
                System.out.println("j: " +j);
            }
            if(!swap){
                return arr;
            }
        }
        return arr;
    }
}
