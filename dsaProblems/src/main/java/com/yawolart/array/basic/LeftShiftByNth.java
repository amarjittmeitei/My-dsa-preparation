package com.yawolart.array.basic;

public class LeftShiftByNth {
    public static void main(String[] args) {
        int n = 1;
        int[] arr = {1,2,3,4,5};
        shiftNth(arr,n);
        System.out.print("Right shift by " + n + ": ");
        for(int i : arr){
            System.out.print(i + " ");
        }
    }

    private static void shiftNth(int[] arr, int n){
        if(n<0){
            System.out.println("Cannot shift negative times");
            return;
        }

        n = n% arr.length;

        //reverse the first n array
        reverse(arr,0,n-1);


        //reverse the remaining array
        reverse(arr,n, arr.length-1);


        //reverse the whole array
        reverse(arr,0, arr.length-1);



    }

    static private void reverse(int[] arr, int fromIndex, int toIndex){
        while(fromIndex<toIndex){
            int temp = arr[fromIndex];
            arr[fromIndex] = arr[toIndex];
            arr[toIndex] = temp;
            fromIndex++;
            toIndex--;
        }
    }

}
