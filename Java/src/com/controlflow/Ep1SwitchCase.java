package com.controlflow;

public class Ep1SwitchCase {
    public static void main(String[] args){
        int x = 2;
        switch (x){
            case 1:
                System.out.println("x is one");
                break;
            case 2:
                System.out.println("x is two");
                break;
            default:
                System.out.println("x is other than one, two");
        }
    }
}
