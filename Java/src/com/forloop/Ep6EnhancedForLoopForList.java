package com.forloop;
import java.util.*;

public class Ep6EnhancedForLoopForList {
    public static void main(String[] args){
        List<String> fruits = Arrays.asList("Apple", "Mango", "Banana");

        for (String fruit: fruits){
            System.out.println(fruit);
        }

        //OR
        // List fruits = Arrays.asList("Apple", "Mango", "Banana");
        //
        //        for (Object fruit: fruits){
        //            System.out.println(fruit);
        //        }
    }
}
