package com.ep6finalAndimmutableObj;

public class Ep1FinalVariable {
    static final int MAX_ITEMS = 5;         // a constant for the program

    public static void main(String[] args) {
        final String orderId = "ORD-7781";  // assigned once, here
        System.out.println("Order " + orderId);
        System.out.println("Max items: " + MAX_ITEMS);
    }
}
