package com.returntype;

public class GreetingMessage {
    public static void main(String[] args){
        System.out.println(greeting("Ashwin"));
    }
    public static String greeting(String name){
        return "hello "+ name +"!";
    }
}
