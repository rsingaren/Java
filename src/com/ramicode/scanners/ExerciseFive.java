package com.ramicode.scanners;

import java.util.Scanner;

public class ExerciseFive {
    public static void main(String[] args) {
        // create a Scanner object - remember to import `java.util.Scanner` at the top of your file!
        // create a variable which is assigned to the value passed into the scanner from the terminal
        // print this variable
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string : ");
        String str = sc.nextLine();
        System.out.println("The value entered is " + str.toUpperCase());
        /*
        Write a program that receives numbers as program arguments and prints to console if numbers are even or odd
        You might compile and run the program via command line or by editing configuration and pass program arguments
        */
        for (String num : args) {
            try {
                if (Integer.parseInt(num)%2 == 0) {
                    System.out.println(num + " is even.");
                }
                else {
                    System.out.println(num + " is odd.");
                }
            }
            catch (NumberFormatException e) {
                System.out.println(num + " is not a valid integer!");
            }
        }

    }
}
