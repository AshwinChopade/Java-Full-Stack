package com.ep5Inheritance.inheritance2;

public class Main {
    public static void main(String[] args) {
        // Create a new Bike object which initializes properties via its default constructor
        Bike myBike = new Bike();

        // Accessing properties using getters rather than direct property access
        System.out.println("Bike Wheels: " + myBike.getWheels());       // Expected output: 2
        System.out.println("Bike Fuel Tank Capacity: " + myBike.getFuelTank() + " liters");  // Expected output: 14 liters
        System.out.println("Bike Handle: " + myBike.getHandle());         // Expected output: short handled
    }
}
