// Java program to find numbers dividable by 3

package com.numbers;

//Main class
public class Main {

    // Main method to run java program
    public static void main(String[] args) {

        //Creating an array with length 18
        int [] array = new int [18];

        // Number to add to array
        int number = 0;

        // Adding numbers to array
        for (int index = 0; index < 18; index++) {

            array[index] = number;
            number += 102;
        }

        // Iterating through array
        for (int index = 0; index < 18; index++) {

            //Condition
            if (array[index] % 3 == 0) {

                // Printing the result to console
                System.out.println( array[index] + " is dividable by 3.");

            } else {

                // Printing the result to console
                System.out.println( array[index] + " is not dividable by 3.");

            }
        }
    }
}