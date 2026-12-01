package com.whileloop;

public class Ep4SumOfDigit {
    public static void main(String[] args){
        int X= 1234;
        int sumOfDigit= 0;

        while(true){
            sumOfDigit += X % 10;
            X = X/10;

            if (X<1){
                break;
            }
        }
        System.out.println("Sum of Digit = "+ sumOfDigit);
    }
}
