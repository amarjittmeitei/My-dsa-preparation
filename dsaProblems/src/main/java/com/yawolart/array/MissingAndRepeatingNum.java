package com.yawolart.array;

import java.util.ArrayList;
import java.util.List;

public class MissingAndRepeatingNum {
    public static void main(String[] args) {
        int[] arr = {4,3,2,1,2,7,6};
        ArrayList<Integer> ans = findTwoElement(arr);
        System.out.println("Repeating no. "+ans.get(0));
        System.out.println("Missing no. " +ans.get(1));
    }

    private static ArrayList<Integer> findTwoElement(int arr[]) {
        ArrayList<Integer> ans = new ArrayList<>();

        for(int i = 0; i<arr.length; i++){
            arr[i]--;
        }

        for(int i = 0; i<arr.length; i++){
            arr[arr[i]%arr.length] += arr.length;
        }

        for(int i = 0; i<arr.length; i++){
            if(arr[i]/arr.length == 2){
                ans.add(i+1);
            }
        }

        for(int i = 0; i<arr.length; i++){
            if(arr[i]/arr.length == 0){
                ans.add(i+1);
            }
        }


        return ans;
    }
}
