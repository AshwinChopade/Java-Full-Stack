package com.ep5Inheritance;

public class Vehicle {
    private String engine;
    private int wheels;
    private int seats;
    private String fuelTank;
    private boolean lights;

    public Vehicle(String engine, int wheels, int seats, String fuelTank, boolean lights){
        this.engine= engine;
        this.wheels= wheels;
        this.seats= seats;
        this.fuelTank= fuelTank;
        this.lights= lights;
    }

    public void displaySpec(){
        System.out.println("Engine: " + engine);
        System.out.println("Wheels: " + wheels);
        System.out.println("Seats: " + seats);
        System.out.println("Fuel Tank Capacity: " + fuelTank);
        System.out.println("Lights present: " + lights);

    }
}
