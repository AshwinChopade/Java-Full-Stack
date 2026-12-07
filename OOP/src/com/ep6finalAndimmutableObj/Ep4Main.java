package com.ep6finalAndimmutableObj;

public class Ep4Main {
    public static void main(String[] args) {
        Ep4MoneyImmutableClass price = new Ep4MoneyImmutableClass(120, "USD");
        Ep4MoneyImmutableClass shared = price;            // two variables, one object
        Ep4MoneyImmutableClass withTip = price.plus(15);  // a new object

        //price and shared are two names for one object, which is normally risky

        System.out.println("price   = " + price);
        System.out.println("shared  = " + shared);
        System.out.println("withTip = " + withTip);  //price.plus(15) builds a brand new Money with 135
        System.out.println(price);  //everyone holding the first one still sees 120 USD
    }
}
