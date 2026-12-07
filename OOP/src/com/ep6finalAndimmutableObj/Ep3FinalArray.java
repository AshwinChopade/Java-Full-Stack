package com.ep6finalAndimmutableObj;

public class Ep3FinalArray {
    public static void main(String[] args){
        final int[] scores = {72, 85, 90};   //scores keep this array but variable never points to another array
        scores[0] = 100;    // allowed: same array, new content.
        //changing a cell is allowed in the same array
        System.out.println("First score: " + scores[0]);

        //scores= new int[3];   a new array is refused, cannot assigned a new value to variable scores
    }
}
