package com.yawolart.array.basic;

//print extreme elements in alternate manner
//1,2,3,4,5 -> 1,5,2,4,3
//TC - O(N)
//SC - O(1) + O(1)
public class ExtremeElementAlternate {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        System.out.print("Original array: ");
        for(int i: arr){
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.print("Printing the extreme elements in alternate manner: ");
        printExtremeElementsInAlternate(arr);
    }

    private static void printExtremeElementsInAlternate(int[] arr){
        int i = 0;
        int j = arr.length-1;

        while(i<j){
            System.out.print(arr[i] + " " + arr[j] + " ");
            i++;
            j--;
        }
        if(i == j)
            System.out.println(arr[i]);
    }

}
