package com.yawolart.array.basic;

import java.util.HashMap;
import java.util.Map;

public class HighestFreqElements {
    public static void main(String[] args) {
        int[] arr = {1,1,1,2,3,3,3,3,4,5,1,1};
        System.out.println("Highest freq element: " +
                findHighestFreqElement(arr));
    }

    private static Integer findHighestFreqElement(int[] arr){
        Map<Integer,Integer> freq = new HashMap<>();
        int highestCount = 0;
        Integer highestCountElement = null;
        for(int i = 0; i< arr.length; i++){
            if(!freq.containsKey(arr[i])){
                freq.put(arr[i], 0);
            }
            freq.put(arr[i],freq.get(arr[i])+1);
            if(freq.get(arr[i])>highestCount){
                highestCount = freq.get(arr[i]);
                highestCountElement = arr[i];
            }
        }
        return highestCountElement;
    }
}
