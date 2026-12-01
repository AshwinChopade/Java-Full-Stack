package com.methods;

public class Ep2MethodsWithParameter {
    public static void main(String[] args){
        loop(1,20);
        System.out.println("-------");
        loop(20,40);
    }

    public static void loop(int start, int stop){
        for(; start<stop; start++){
            System.out.println(start);
        }
    }

}
