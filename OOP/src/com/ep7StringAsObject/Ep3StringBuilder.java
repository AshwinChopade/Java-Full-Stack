package com.ep7StringAsObject;

public class Ep3StringBuilder {
    public static void main(String[] args) {
        String[] items = {"Pen", "Notebook", "Tape"};
        StringBuilder basket = new StringBuilder("Basket:");  //one builder starts with "basket", a box that can grow
        for (String item : items) { //each pass add in same builder
            basket.append(" ");
            basket.append(item);                 // grows the same builder
        }
        String summary = basket.toString();      // a normal String again
        System.out.println(summary);
    }
}
