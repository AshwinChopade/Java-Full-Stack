package com.ep5constructor;

public class Car {
    private String door;
    private String engine;
    private String driver;
    private int speed;

    public Car(){
        this.door= "Closed";
        this.engine= "Off";
        this.driver= "Seated";
        this.speed= 0;

    }

    public Car(String door, String engine, String driver, int speed){
        this.door=door;
        this.engine = engine;
        this.driver= driver;
        this.speed= speed;
    }

    public void startCar(){
        System.out.println("Car Details:");
        System.out.println("Door Status: " + door);
        System.out.println("Engine Status: " + engine);
        System.out.println("Driver Status: " + driver);
        System.out.println("Speed: " + speed + " km/h");
    }
}
