package com.yawolart.lowestCommonMultiple;

public class LCM {
    public static void main(String[] args) {
        int num1 = 4;
        int num2 = 6;
        int tempNum1 = num1;
        int tempNum2 = num2;
        int gcd;
        int lcm;

        while(num1!=0){
            gcd = num1;
            num1 = num2%num1;
            num2 = gcd;
        }
        gcd = num2;
        lcm = (tempNum1*tempNum2)/gcd;
        System.out.println("The LCM is " + lcm);
    }
}
