package com.ep7StringAsObject;

public class Ep4FormatText {
    public static void main(String[] args) {
        String item = "Pen";
        int qty = 7;
        // [ ] show where the spaces go.
        System.out.printf("[%s]%n", item);    // as it is
        System.out.printf("[%8s]%n", item);   // 8 wide, right aligned
        System.out.printf("[%-8s]%n", item);  // - = left aligned
        System.out.printf("[%d]%n", qty);     // whole number
        System.out.printf("[%4d]%n", qty);    // 4 wide
        System.out.printf("[%04d]%n", qty);   // 0 = zeros
    }
}
