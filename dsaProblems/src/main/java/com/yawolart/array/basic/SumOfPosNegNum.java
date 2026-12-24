package com.yawolart.array.basic;

//Some of all positive numbers and sum of all negative numbers
//in an array

//CODE: SELF
public class SumOfPosNegNum {
    public static void main(String[] args) {
        int[] arr = {3,6,-2,5,-8,0};
        posNegSumPrint(arr);
    }

    private static void posNegSumPrint(int[] arr){
        int posSum = 0;
        int negSum = 0;

        for(int i : arr){
            if(i>0){ // add to positive number sum
                posSum += i;
            }else if(i<0){ //add to negative number sum
                negSum += i;
            }else {
                continue; // if zero skip
            }
        }

        System.out.println("All positive numbers sum: " + posSum);
        System.out.println("All negative numbers sum: " + negSum);
    }
}




