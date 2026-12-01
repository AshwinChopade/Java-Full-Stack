package com.ep4accessModifier;

public class Ep2Main {
    public static void main(String[] args) {
        Ep1Account savings = new Ep1Account("Priya");
        savings.deposit(500.0);
        savings.deposit(-200.0);        // refused by deposit()
        savings.deposit(150.0);
        System.out.println("Balance: " + savings.getBalance());
    }
}
