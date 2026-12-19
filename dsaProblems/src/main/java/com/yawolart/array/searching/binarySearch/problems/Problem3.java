package com.yawolart.array.searching.binarySearch.problems;

/*
    PROBLEM STATEMENT:
        Find the nearest int less than or equal to the sqrt of N
*/
public class Problem3 {
    public static void main(String[] args) {
        int num = 80;
        System.out.println("The nearest int sqrt of " + num + " is " +
                doFindSqrtNoOverflow(num));
    }

    private static int doFindSqrt(int num){
        int start = 0;
        int end = num;
        int mid;
        int ans = num;

        while(start<=end){
            mid = start + (end-start)/2;
            //mid*mid -> may cause overflow
            if(mid*mid < num){
                start = mid + 1;
                ans = mid;
            }
            //mid*mid -> may cause overflow
            else if(mid*mid > num){
                end = mid -1;
            }else{
                return mid;
            }
        }
        return ans;
    }

    //avoiding mid*mid
    //replaced (mid*mid > num) -> (mid > (num/mid))
    //replaced (mid*mid < num) -> (mid < (num/mid))
    //but, when mid == 0 throw ArithmeticException
    //So, if(num == 0) return 0
    private static int doFindSqrtNoOverflow(int num){
        //avoiding ArithmeticException of divide by zero
        if(num < 2) return num;

        int start = 0;
        int end = num;
        int mid;
        int ans = num;

        while(start<=end){
            mid = start + (end-start)/2;
            //overflow fixed here
            if(mid < num/mid){
                start = mid + 1;
                ans = mid;
            }
            //overflow fixed here
            else if(mid > num/mid){
                end = mid -1;
            }else{
                return mid;
            }
        }
        return ans;
    }
}
