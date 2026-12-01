package com.controlflow;

public class Ep3SwitchWithString {
    public static void main(String[] args){
        String command = "Start";
        switch (command.toLowerCase()){
            case "start":
                System.out.println("System is starting");
                break;
            case "stop":
                System.out.println("System is stopping");
                break;
            case "restart":
                System.out.println("System is restarting");
                break;
            default:
                System.out.println("Nothing happen");
        }
    }
}
