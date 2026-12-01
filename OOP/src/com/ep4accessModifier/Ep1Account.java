package com.ep4accessModifier;

public class Ep1Account {
        private String owner;       // only Account's code can use these
        private double balance;

        public Ep1Account(String owner) {
            this.owner = owner;
        }

        public double getBalance() {    // others may read it
            return balance;
        }

        public void deposit(double amount) {
            if (amount <= 0) {          // check before changing
                System.out.println("Rejected deposit: " + amount);
                return;
            }
            balance = balance + amount;
        }
    }

