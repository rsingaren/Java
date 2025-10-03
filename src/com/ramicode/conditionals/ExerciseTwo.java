package com.ramicode.conditionals;

public class ExerciseTwo {
    public static void main(String[] args) {
        // create an integer variable
        // create a second integer variable
        // create an `if` statement which compares the two variables and prints to the console if they are equal
        int a = 4;
        int b = 4;
        if (a==b) {
            System.out.println("a and b are equal!");
        }
        // create a string variable
        // create a second string variable which has the same value as the first
        // create an `if` statement which compares the two variables and prints to the console if they are equal
        String var = "Rami";
        String var2 = var;
        if (var == var2) {
            System.out.println("var and var2 are pointing to same object!");
        }
        // create a string variable using the `new` keyword
        // create a second string variable which has the same value as the first, again using the `new` keyword
        // create an `if` statement which compares the two variables and prints to the console if they are equal
        String s1 = new String("Rami");
        String s2 = new String("Rami");
        if (s1 != s2) {
            System.out.println("s1 and s2 are pointing to different objects!");
        }
        // create two `int` variables. Assign them values
        // create an `if` statement which compares whether one value is greater than the other
        // print something to the console if the condition is met
        // create an `else` statement which prints to the console if the above condition is NOT met
        int num1 = 5;
        int num2 = 4;
        if (num1 > num2) {
            System.out.println("num1 is greater than num2.");
        }
        else {
            System.out.println("num1 is less than or equal to num2.");
        }
        // create three `int` variables. Assign them values with the first value sitting between the other two
        // create an `if` statement which compares whether the first value is greater than the second AND less than the third
        // print something to the console if the condition is met
        // create an `else` statement which prints to the console if the above condition is NOT met
        int num3 = 7;
        if ((num1 > num2) && (num1 < num3)) {
            System.out.println("num1 greater than num2 and less than num3");
        }
        else {
            System.out.println("num1 doesn't lie between num2 and num3");
        }
        // create a String variable and assign it a value
        // create an `if` statement which grabs the first letter of your word and compares it against a Character value
        // print something to the console if the condition is met
        String s = "Ramireddy";
        if (Character.toLowerCase(s.charAt(0)) == Character.toLowerCase('R') ) {
            System.out.println("characters are equal!");
        }
        // create a String variable and assign it a value
        // create a `for` loop which wraps around your answer from Question 7
        // modify your `if` statement to check the character at each index
        // print something to the console if the condition is met
        String name = "Ramireddy";
        for (int i=0; i<name.length(); i++) {
            if (name.charAt(i) == 'e') {
                System.out.println("character matched at index " + i);
                break;
            }
        }
        // create a for loop which goes from 0 to 20
        // print each even value
        for (int i=1; i<=20; i++) {
            if (i%2 == 0) {
                System.out.print(i + " ");
            }
        }
    }
}
