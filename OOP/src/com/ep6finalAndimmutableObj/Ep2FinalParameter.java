package com.ep6finalAndimmutableObj;

public class Ep2FinalParameter {

        // final: the method can read bill but cannot change it
        static int withTip(final int bill) {
           // bill = bill+ bill/10;     // we cannot addnew value to bill
            return bill + bill / 10;            // 10% tip
        }

        public static void main(String[] args) {
            System.out.println("Bill 80:  " + withTip(80));
            System.out.println("Bill 150: " + withTip(150));
        }
    }

