package com.yawolart.array.basic;

public class FibonacciSeries {
    public static void main(String[] args) {
        doFibonacci(10);
    }
    private static void doFibonacci(int count){
        int first = 0;
        int second = 1;
        System.out.println("Fibonacci series: ");
        System.out.println(first);
        System.out.println(second);

        for(int i = 2; i<count; i++){
            int third = first + second;
            System.out.println(third);
            first = second;
            second = third;
        }
    }
}
