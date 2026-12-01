package com.ep4accessModifier;

public class Ep3Customer {
    private String name;
    private int age;

    public Ep3Customer(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    // A setter that checks: a bad age never reaches the field
    public void setAge(int age) {
        if (age < 0 || age > 120) {
            System.out.println(name + ": invalid age " + age);
            return;
        }
        this.age = age;
    }
}
