package com.yawolart.array.sorting;

public class SelectionSort {
    public static void main(String[] args) {
        int[] arr = {5,3,2,1,4};
        doSort(arr);
        System.out.print("Sorted array: ");
        for(int i : arr){
            System.out.print(i + " ");
        }
    }

    private static void doSort(int[] arr){
        for(int i = 0; i<arr.length-1; i++){
            int min = i;
            for(int j = i+1; j<arr.length; j++){
                //if(arr[j] < arr[min]) // -> for desc
                if(arr[j] < arr[min]) // -> for asc
                    min = j;
            }
            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }
    }
}
