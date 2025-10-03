package com.ramicode.methods;

public class ExerciseFour {
    public static void main(String[] args) {
        System.out.println("sum = " + findSum(5,6));
        System.out.println("negation = " + negate(-2));
        System.out.println("Equal? : " + checkEquality(5,0));
        findLarger(4,7);
        System.out.println("Capitalize first letter : " + capitalizeFirst("rami"));
        System.out.println("Number of Items in array : " + getNumberOfItems(new String[]{"hi", "there", "hello"}));
        printNumberOfWords("The sun is red.");
    }

    private static int findSum(int a, int b) {
        return a+b;
    }

    private static int negate(int a) {
        return -a;
    }

    private static boolean checkEquality(int a, int b) {
        return a==b;
    }

    private static void findLarger(int a, int b) {
        if (a>b) {
            System.out.println("The first number is larger");
        }
        else if (a<b) {
            System.out.println("The second number is larger");
        }
        else {
            System.out.println("The numbers are equal");
        }
    }

    private static String capitalizeFirst(String word) {
        if (word == null || word.isEmpty()) {
            return "";
        }
        char ch = Character.toUpperCase(word.charAt(0));
        return ch + word.substring(1);
    }

    private static int getNumberOfItems(String[] words) {
        return words.length;
    }

    private static void printNumberOfWords(String sentence) {
        int count = sentence.split(" ").length;
        System.out.println("The sentence contains " + count + " words");
    }
}
