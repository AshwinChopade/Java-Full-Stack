package com.ep6Inheritance.inheritance2;

public class Bike extends Vehicle{
    // Default constructor for Bike to initialize values
    public Bike() {
        // Using constructor to initialize Bike's properties
        // For example, 'engine' inherited from Vehicle
        setEngine("petrol");  // setting engine type
        setWheels(2);         // Bikes typically have 2 wheels
        setSeats(2);          // Two-person seating arrangement
        setFuelTank(14);      // Fuel tank capacity in liters
        setLights("LED");     // Type of lights used
    }

    // Getter for a specific property (e.g., handle)
    // (Assuming there is a property named 'handle' defined in Bike)
    private String handle = "short handled";  // Initialized property

    public String getHandle() {
        return handle;  // Returns the handle value
    }

    // Similarly, setters can be created if required.
}
