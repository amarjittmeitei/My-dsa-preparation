package com.yawolart.greatestCommonDivisor;

import java.sql.PreparedStatement;

public class GCD {
    public static void main(String[] args) {
        int num1 = 456366;
        int num2 = 99774;

        int result;

        while(num1!=0){
            result = num1;
            num1 = num2%num1;
            num2 = result;
        }

        System.out.println("The GCD is " +num2);
    }
}
