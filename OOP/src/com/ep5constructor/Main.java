package com.ep5constructor;

public class Main {
    public static void main(String[] args){

        Car parkedCar = new Car();  //we are able to write this without argument because we have declared default constructor as well in car class.
        //if there was only parametarized constructor then we to pass argument compulsorily.

        parkedCar.startCar(); //we are accessing startCar() method here so there is no need of getter setter coz method is public and it is accessing private member
        // System.out.println(parkedCar.door); but this is not allowed
        System.out.println("---------------");

        Car runningCar = new Car("Closed","On","Seated",10);

        runningCar.startCar();
    }

}
