package com.forloop;

import java.util.*;

class Person {
    String name;
    int age;

    Person(String name, int age){
        this.name = name;
        this.age = age;
    }
}
public class Ep7ProcessingObjectOverCollection {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>();
        people.add(new Person("Alice", 20));
        people.add(new Person("Bob", 22));
        people.add(new Person("Charlie", 19));

        for (Person s : people) {
            System.out.println(s.name + " is " + s.age + " years old.");
        }
    }
}
