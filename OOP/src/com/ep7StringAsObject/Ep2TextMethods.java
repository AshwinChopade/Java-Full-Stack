package com.ep7StringAsObject;

public class Ep2TextMethods {
    public static void main(String[] args) {
        String raw = "  laptop stand  ";
        String item = raw.strip();                    // a new String without the edge spaces
        System.out.println("[" + item + "]");
        System.out.println(item.substring(0, 6));     // characters 0 to 5
        System.out.println(item.replace(" ", "-"));   // space becomes a dash
        String[] words = item.split(" ");             // cut wherever there is a space
        System.out.println(words.length + " words");
        System.out.println(item.charAt(0));           // the first character
        System.out.println("[" + raw + "]");          // raw never changed
        //Strings are immutable (like the Money class): every method reads the String and returns a new value.
        System.out.println(raw.charAt(2));
        System.out.println(words);
    }
}
