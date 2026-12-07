package com.ep6finalAndimmutableObj;

public final class Ep4MoneyImmutableClass {    //a final class can't have child classes. Write class TipMoney extends Money and Java says "cannot inherit from final Money".
    private final int amount;          // set once, in the constructor
    private final String currency;

    public Ep4MoneyImmutableClass(int amount, String currency) {
        this.amount = amount;
        this.currency = currency;
    }

    // No setters. Adding returns a NEW Money
    public Ep4MoneyImmutableClass plus(int extra) {    //plus doesn't change this object. It returns a new Money
        return new Ep4MoneyImmutableClass(amount + extra, currency);
    }

    public String toString() {
        return amount + " " + currency;
    }

    // final method: no child class can replace it
    public final String label() {   //label() is a final method: a child class couldn't replace it
        return "Money in " + currency;
    }
}
