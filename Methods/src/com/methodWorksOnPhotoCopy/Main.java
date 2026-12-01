package com.methodWorksOnPhotoCopy;

public class Main {

        static void doubleIt(int x) {
            x = x * 2;   // It doubles it own copy. The copy live until method runs
        }

        static int twice(int x) {
            return x * 2;  // return it and store it
        }

        public static void main(String[] args) {
            int n = 10;
            doubleIt(n);
            System.out.println("n = " + n);     // n is untouched, It is still 10

            n = twice(n);
            System.out.println("n = " + n);   // return it and store it, now n become 20
        }
    }

