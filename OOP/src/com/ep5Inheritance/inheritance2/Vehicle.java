package com.ep5Inheritance.inheritance2;

public class Vehicle {
    // Private properties for encapsulation
    private String engine;
    private int wheels;
    private int seats;
    private int fuelTank;
    private String lights;

    // Default constructor can be used to set default values if needed
    public Vehicle() {
        // Optionally initialize with default values
    }

    // Getters for accessing the properties safely
    public String getEngine() {
        return engine;
    }

    public int getWheels() {
        return wheels;
    }

    public int getSeats() {
        return seats;
    }

    public int getFuelTank() {
        return fuelTank;
    }

    public String getLights() {
        return lights;
    }

    // Setters to modify the private properties
    public void setEngine(String engine) {
        this.engine = engine;
    }

    public void setWheels(int wheels) {
        this.wheels = wheels;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public void setFuelTank(int fuelTank) {
        this.fuelTank = fuelTank;
    }

    public void setLights(String lights) {
        this.lights = lights;
    }
}
