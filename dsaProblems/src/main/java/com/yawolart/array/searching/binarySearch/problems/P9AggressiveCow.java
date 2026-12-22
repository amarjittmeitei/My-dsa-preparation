package com.yawolart.array.searching.binarySearch.problems;
/*
    PROBLEM 9 : Aggressive Cow problem
*/

public class P9AggressiveCow {
    public static void main(String[] args) {
        int[] stall = {1,2,4,8,9};
        int cows = 3;
        System.out.println("the max of min distance is " + findDistance(stall,cows));
    }

    private static int findDistance(int[] stall, int cows){
        int start = Integer.MAX_VALUE;
        int end = 0;
        int mid;
        int ans = -1;

        for(int i : stall){
            if(i <= start){
                start = i;
            }else{
                end = i;
            }
        }

        end = end-start;

        while(start<=end){
            mid = start + (end-start)/2;
            int count = 1;
            int pos = stall[0];

            for(int i = 1; i<stall.length; i++){
                if(pos+mid<=stall[i]){
                    count++;
                    pos = stall[i];
                }
            }

            if(count<cows){
                end = mid -1;
            }else{
                ans = mid;
                start = mid + 1;
            }
        }

        return ans;
    }

}
