package com.yawolart.array.twoPointer;
/*
    PAIR WITH GIVEN DIFFERENCE

*/

public class PairGivenDiff {
    public static void main(String[] args) {
        int[] arr = {2,3,5,10,50,80};
        int target = 45;
        findPair(arr,target);
    }

    private static int[] findPair(int[] arr, int target){
        int start = 0;
        int end = 1;

        while(start < end){
            if(arr[end] - arr[start] == target){
                System.out.println("the two values are " + arr[start]+" and "+arr[end]);
                return new int[] {start,end};
            }else if(arr[end] - arr[start] < target){
                end++;
            }else{
                start++;
            }
        }
        return new int[]{-1,-1};
    }
}
