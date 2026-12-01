package com.ep8Inheritance;

public class Bike extends Vehicle {
    private String handles;

    public Bike(String engine, int wheels, int seats, String fuelTank, boolean lights, String handles){
        super(engine,wheels,seats,fuelTank,lights);
        this.handles=handles;
    }

    @Override
    public void displaySpec(){
        super.displaySpec();
        System.out.println("Handle: " + handles);

    }
}
