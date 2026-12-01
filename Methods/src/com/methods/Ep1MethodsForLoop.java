package com.methods;

public class Ep1MethodsForLoop {
    public static void main(String[] args){
        loop1();
        System.out.println("-------");
        loop2();
    }

    public static void loop1(){
        for(int i =0; i<=10; i++){
            System.out.println(i);
        }
    }
    public static void loop2(){
        for (int i=10; i<=20; i++){
            System.out.println(i);
        }
    }
}
