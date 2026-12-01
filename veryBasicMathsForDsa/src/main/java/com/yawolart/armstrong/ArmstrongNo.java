package com.yawolart.armstrong;

public class ArmstrongNo {
    public static void main(String[] args) {
        int num = 153; //some armstrong numbers are 153, 370, 371, 9474
        System.out.println("The number: " + num);
        if(num<=0){
            System.out.println("The number is not Armstrong no.");
            return;
        }
        int totalDigit = 0;
        int tempNum = num;
        //avoiding floating point bug
        //totalDigit = (int) Math.floor(Math.log10(num)) + 1; //-> O(1)
        while(tempNum>0){
            totalDigit++;
            tempNum /= 10;
        }

        System.out.println("Total digit: " + totalDigit);
        long sum = 0;

        tempNum = num;

        while(tempNum>0){
            int mult = 1;
            int digit = tempNum % 10;
            for(int i = 0; i<totalDigit; i++){
                mult *= digit;
            }
            sum += mult;
            tempNum /= 10;
        }

        System.out.println("Result: " +sum);
        if(sum!=num){
            System.out.println("The number is not Armstrong number");
            return;
        }
        System.out.println("The number is Armstrong number");
    }
}
