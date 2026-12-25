package com.yawolart.array;

//finding the element with frequency higher than arr.lengt/2

public class HighestFreqEle{
    public static void main(String[] args) {
        int[] arr = {3,3,2,3,1,3,2,2,1,3,3};
        System.out.println("The element with highest frequency is " +
                majorityElement(arr));
    }
    private static int majorityElement(int[] nums) {
        int candidate = 0;
        int vote = 0;

        for(int i = 0; i<nums.length; i++){
            if(vote == 0){
                candidate = nums[i];
                vote++;
            }else{
                if(nums[i] == candidate){
                    vote++;
                }else{
                    vote--;
                }
            }
        }
        if(vote<1){
            System.out.println("There is no majority candidate");
        }
        return candidate;
    }
}
