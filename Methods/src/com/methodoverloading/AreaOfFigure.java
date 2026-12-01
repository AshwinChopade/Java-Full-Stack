package com.methodoverloading;

public class AreaOfFigure {
    public static void main(String[] args){
        System.out.println("Area of square: "+ area(5.3));
        System.out.println("Area of square: "+ area(5));
        System.out.println("Area of rectangle: "+ area(5,6));

        AreaOfFigure aof = new AreaOfFigure();
        System.out.println("Area of square: "+ aof.areaoffig(5));

    }
    public static int area(int length, int width){
        return length*width;
    }
    public static double area(double side){
        return side*side;
    }
    public static int area(int side){
        return side*side;
    }
    public int areaoffig(int side){
        return side*side;
    }

}
