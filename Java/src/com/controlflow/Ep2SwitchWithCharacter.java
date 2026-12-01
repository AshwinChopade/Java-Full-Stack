package com.controlflow;

public class Ep2SwitchWithCharacter {
    public static void main(String[] args){
        char x = 'c';
        x = Character.toUpperCase(x);
        switch (x){
            case 'A':
                System.out.println("x is A");
                break;
            case 'B':
                System.out.println("x is B");
                break;
            default:
                System.out.println("x is other");
        }
    }
}
