package com.ep7StringAsObject;

public class Ep5FormatDecimal {
    public static void main(String[] args) {
        double price = 3.5;
        System.out.printf("[%.2f]%n", price);   // always 2 places after the dot
        System.out.printf("[%8.2f]%n", price);  // 8 wide in total, 2 after the dot
    }
}
