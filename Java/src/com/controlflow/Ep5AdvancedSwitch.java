package com.controlflow;

public class Ep5AdvancedSwitch {
    public static void main(String[] args){
        int x= 2;
        switch(x){
            case 1 -> System.out.println("X is one");
            case 2 -> System.out.println("X is two");
            default -> System.out.println("X is none");
        }
    }
}
