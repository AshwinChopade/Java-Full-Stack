package com.ep5Inheritance;

public class Main {
    public static void main(String[] args){
        Bike bike = new Bike("500cc Engine", 2, 1, "10L", true, "Drop Handle");
        Car car = new Car("2000cc Engine", 4, 5, "50L", true, "Power Steering",
                "Premium Audio", "Standard", "Dual Zone", "Mini Fridge", "Touch Screen");
        Truck truck = new Truck("4000cc Engine", 6, 3, "150L", true, "Hydraulic Steering",
                "Advanced Audio", "Heavy Duty", "Refrigerated", "20ft Container");

        System.out.println("----- Bike Specifications -----");
        bike.displaySpec();
        System.out.println("\n----- Car Specifications -----");
        car.displaySpec();
        System.out.println("\n----- Truck Specifications -----");
        truck.displaySpec();
    }

}
