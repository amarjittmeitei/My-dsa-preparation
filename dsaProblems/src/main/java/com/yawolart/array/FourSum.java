package com.yawolart.array;

//in this way we can find other 5 sum, 6 sum ....
public class FourSum {
    public static void main(String[] args) {
        int[] arr = {1, 0, -1, 0, -2, 2};
        int target = 0;
        System.out.println("The four sum is there: " + doCheck(arr,target));
    }

    //TC: O(N^3)
    private static boolean doCheck(int[] arr, int target){

        //sort the array first if not

        for(int i = 0; i<arr.length-3; i++){
            int subtarget1 = target - arr[i];
            for(int j = i+1; i<arr.length-2; j++){
                int start = j+1;
                int end = arr.length-1;
                int subTarget2 = subtarget1 - arr[j];
                while(start<end){
                    if(arr[start] > subTarget2 - arr[end]){
                        start++;
                    }else if(arr[start] < subTarget2 - arr[end]){
                        end--;
                    }else{
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
