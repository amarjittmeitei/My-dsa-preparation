package com.yawolart.array.searching.binarySearch.problems;
/*
    PROBLEM: Koko eating banana
    - To find the minimum number of  banana to eat in an hour while the total
    time taken should be within given time.
    - Can not share an hour between two piles
    - Random pile can be peak
*/

import java.util.Arrays;

public class P10KokoEatingBanana {
    public static void main(String[] args) {
        int[] piles = {3,6,11,7};
        int hour = 8;
        System.out.println("The min no. of banana: " + findMinHour(piles,hour));
    }

    private static int findMinHour(int[] piles, int maxHour){
        int start = 0;
        int end = 0;
        int mid;
        int ans = 1;

        for(int i : piles){
            start += i;
            if(i>end){
                end = i;
            }
        }

        start = start/maxHour<=0?1:start/maxHour;
        System.out.println("start: " + start);
        System.out.println("End: " + end);
        while(start<=end){
            mid = start + (end-start)/2;
            int currentHour = 0;
            for(int i=1; i< piles.length; i++){
                currentHour += Math.ceilDiv(piles[i],mid);
            }
            if(currentHour > maxHour){
                start = mid + 1;
            }else{
                ans = mid;
                end = mid - 1;
            }
        }

        return ans;
    }
}
