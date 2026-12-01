package com.ep6Inheritance;

public class Car extends Vehicle{
    private String steering;
    private String musicSystem;
    private String seatBelt;
    private String airConditioner;
    private String fridge;
    private String entertainmentSystem;

    public Car(String engine, int wheels, int seats, String fuelTank, boolean lights,
               String steering, String musicSystem, String seatBelt,
               String airConditioner, String fridge, String entertainmentSystem){
        super(engine,wheels,seats,fuelTank,lights);
        this.steering=steering;
        this.musicSystem = musicSystem;
        this.seatBelt = seatBelt;
        this.airConditioner = airConditioner;
        this.fridge = fridge;
        this.entertainmentSystem = entertainmentSystem;
    }

    @Override
    public void displaySpec() {
        super.displaySpec();
        System.out.println("Steering: " + steering);
        System.out.println("Music System: " + musicSystem);
        System.out.println("Seat Belt: " + seatBelt);
        System.out.println("Air Conditioner: " + airConditioner);
        System.out.println("Fridge: " + fridge);
        System.out.println("Entertainment System: " + entertainmentSystem);
    }
}
