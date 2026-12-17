package com.yawolart.array.sorting;

public class InsertionSort {
    public static void main(String[] args) {
        int[] arr = {7,4,2,3,5};
        System.out.print("The array: ");
        for(int i : arr){
            System.out.print(i + " ");
        }
        System.out.println();
        doSort(arr);
        System.out.print("Sorted array: ");
        for(int i : arr){
            System.out.print(i + " ");
        }
    }

    private static void doSort(int[] arr){
        for(int i = 1; i< arr.length; i++){
            int temp = arr[i];
            int j = i-1;
            while(j>=0){
                if(temp< arr[j]){
                    arr[j+1] = arr[j];
                }else {
                    break;
                }
                j--;
            }
            arr[j+1] = temp;
            System.out.print("Pass("+i+"): ");
            for(int k : arr){
                System.out.print(k + " ");
            }
            System.out.println();
        }
    }
}
