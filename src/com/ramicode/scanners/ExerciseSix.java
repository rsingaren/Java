package com.ramicode.scanners;

import java.util.Random;
import java.util.Scanner;

public class ExerciseSix {
    //Run this program via command line!!!
    public static void main(String[] args) {
        /*
        Write a program that takes an input number from the console and prints if number is prime
        Create a method to check if number is prime then use against the input
        */
        try {
            if(checkIfPrime(Integer.parseInt(args[0]))) {
                System.out.println(args[0] + " is prime.");
            }
            else {
                System.out.println(args[0] + " is not prime.");
            }
        }
        catch (NumberFormatException e) {
            System.out.println(args[0] + " is not a valid integer!");
        }
        /*
        Write a method that displays random joke to the user.
        Your program should stop displaying jokes when use inputs no.
        For e.g.
        Want to hear a joke? Yes/No
        if yes then display joke and repeat same question
        if no then program should exit
        */
        String[] jokes = {
                "Why did the Java developer wear glasses? Because he couldn’t C#!",
                "Why do programmers prefer dark mode? Because light attracts bugs.",
                "Why did the computer get cold? It left its Windows open.",
                "Why was the programmer late to work? Because he got stuck in a loop."
        };
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        String response;
        do {
            System.out.print("Want to hear a joke? (Yes/No) : ");
            response = sc.nextLine().trim();
            if (response.equalsIgnoreCase("yes")) {
                int jokeIndex = rand.nextInt(jokes.length);
                System.out.println(jokes[jokeIndex]);
            }
        } while (!response.equalsIgnoreCase("no"));
        System.out.println("Program exited. Have a nice day!");
    }

    private static boolean checkIfPrime(int num) {
        if (num <= 1) {
            return false;
        }
        for (int i=2; i<=Math.sqrt(num); i++) {
            if (num%i == 0) {
                return false;
            }
        }
        return true;
    }
}
