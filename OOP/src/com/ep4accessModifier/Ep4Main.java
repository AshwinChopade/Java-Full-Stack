package com.ep4accessModifier;

public class Ep4Main {
    public static void main(String[] args) {
        Ep3Customer priya = new Ep3Customer("Priya");
        priya.setAge(29);
        priya.setAge(-4);           // rejected: age stays 29
        priya.setAge(250);          // rejected too
        System.out.println("Priya's age: " + priya.getAge());
    }
}
