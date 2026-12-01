package com.ep3addingfunctionalitytoclass;

public class Main {
    public static void main(String[]args){
        Car car = new Car();
        car.setDoors("CLOSED");        //If we dont set this values then there will be nullpointerexception
        car.setDriver("SEATED");       // ---------------------------||------------------------------------
        car.setEngine("ON");           // ---------------------------||------------------------------------
        car.setSpeed(10);              // ---------------------------||------------------------------------
        System.out.println(car.run());
    }

}
