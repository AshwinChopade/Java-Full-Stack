package com.ep7StringAsObject;

public class Ep1StringPool {
    public static void main(String[] args) {
        String first = "Java";               // literal: kept on the shared pool shelf
        String second = "Java";              // same text, so it points at the same box
        String third = new String("Java");   // new: always builds its own box

        System.out.println("first == second: " + (first == second));   //== compares the arrow/ compare references. Both arrows end at same box:- true
        System.out.println("first == third:  " + (first == third)); // The arrows end at differnt boxes: false
        System.out.println("equals:          " + first.equals(third));  // equals compares the letters. Both contains java:- true
    }
}
