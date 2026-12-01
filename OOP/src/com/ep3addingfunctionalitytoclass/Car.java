package com.ep3addingfunctionalitytoclass;

public class Car {
    private String doors;
    private String engine;
    private String driver;
    private int speed;

    public void setDoors(String doors){
        this.doors= doors;
    }

    public void setEngine(String engine){
        this.engine= engine;
    }

    public void setDriver(String driver){
        this.driver=driver;
    }

    public void setSpeed(int speed){
        this.speed=speed;
    }

    public String getDoors(){
        return doors;
    }

    public String getEngine(){
        return engine;
    }

    public String getDriver(){
        return driver;
    }

    public int getSpeed(){
        return speed;
    }

    public String run(){
        if (doors.equals("CLOSED") && engine.equals("ON") && driver.equals("SEATED") && speed>0){
            return "Car is running";
        }else{
            return "Car is not running";
        }
    }
}
