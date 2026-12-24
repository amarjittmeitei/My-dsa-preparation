package com.yawolart.array.basic;

import java.util.HashMap;
import java.util.Map;

public class HighestFreqElementsDebug {
    public static void main(String[] args) {
        int[] arr = {1,1,1,2,3,3,3,3,4,5,1,1};
        System.out.println("Highest freq element: " +
                findHighestFreqElement(arr));
    }

    private static Integer findHighestFreqElement(int[] arr){
        Boolean debug = true;
        Map<Integer,Integer> freq = new HashMap<>();
        int highestCount = 0;
        Integer highestCountElement = null;
        for(int i = 0; i< arr.length; i++){
            if(debug)System.out.println("Comming: " + arr[i] +" on " +i);
            if(!freq.containsKey(arr[i])){
                if(debug)System.out.println("New entry: " + arr[i]);
                freq.put(arr[i], 0);
            }
            freq.put(arr[i],freq.get(arr[i])+1);
            if(debug)System.out.println("Updated count: " + freq.get(arr[i]));
            if(freq.get(arr[i])>highestCount){
                highestCount = freq.get(arr[i]);
                highestCountElement = arr[i];
                if(debug)System.out.println("Updated highestCount: " + highestCount);
                if(debug)System.out.println("Updated highestCountElement: " + highestCountElement);
            }
            if(debug)System.out.println("Current highestCount: " + highestCount);
            if(debug)System.out.println("Current highestCountElement: " + highestCountElement);
            if(debug)System.out.println("Current map: " + freq);
            if(debug)System.out.println("========================================");
        }

        if(debug)System.out.println(freq);

        return highestCountElement;
    }
}
