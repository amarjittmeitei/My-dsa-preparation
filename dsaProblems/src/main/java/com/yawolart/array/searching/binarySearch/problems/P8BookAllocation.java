package com.yawolart.array.searching.binarySearch.problems;
/*
    BOOK ALLOCATION PROBLEM

    same with: Painter partition problem
*/

public class P8BookAllocation {
    public static void main(String[] args) {
        //int[] books = {12,34,67,90};
        int[] books = {10,20,30,40};
        int studentCount = 2;
        System.out.println("the minimum page: " + findPageCount(books,studentCount));
    }

    private static int findPageCount(int[] books, int student){
        int start = 0;
        int end = 0;
        int ans = -1;
        int mid;
//        int count;


        for(int i = 0;i<books.length; i++){
            end += books[i];
            if(books[i]>start){
                start = books[i];
            }
        }

        while(start <= end){
            mid = start + (end-start)/2;
            int page = 0;
            int count = 1;
            for(int i = 0; i<books.length; i++){
                page += books[i];
                if(page>mid){
                    count++;
                    page = books[i];
                }
            }
            if(count <= student){
                end = mid -1;
                ans = mid;
            }else{
                start = mid + 1;
            }
        }
        return ans;
    }
}
