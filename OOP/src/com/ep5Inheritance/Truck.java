package com.ep5Inheritance;

public class Truck extends Vehicle{
    private String steering;
    private String musicSystem;
    private String seatBelt;
    private String airConditioner;
    private String container;

    public Truck(String engine, int wheels, int seats, String fuelTank, boolean lights,
                 String steering, String musicSystem, String seatBelt, String airConditioner, String container) {
        super(engine, wheels, seats, fuelTank, lights);
        this.steering = steering;
        this.musicSystem = musicSystem;
        this.seatBelt = seatBelt;
        this.airConditioner = airConditioner;
        this.container = container;
    }

    @Override
    public void displaySpec() {
        super.displaySpec();
        System.out.println("Steering: " + steering);
        System.out.println("Music System: " + musicSystem);
        System.out.println("Seat Belt: " + seatBelt);
        System.out.println("Air Conditioner: " + airConditioner);
        System.out.println("Container: " + container);
    }
}
