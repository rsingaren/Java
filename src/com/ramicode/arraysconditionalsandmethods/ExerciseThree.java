package com.ramicode.arraysconditionalsandmethods;

public class ExerciseThree {
    public static void main(String[] args) {
        System.out.println("Reversed string : " + reverseString("Ramireddy"));
        System.out.println("Transformed string : " + transformString("  rami  co   d  e     "));
        System.out.println("Longest string: " + findLongest(new String[] {"hello", "bingo", "ola", "bye", "ciao"}));
    }
    /*
    Write a method that reverses any String and print to console
    Input should be a string
    Output should be reversed input
    */
    private static String reverseString(String word) {
        if (word == null || word.isEmpty()) {
            return word;
        }
        StringBuilder result = new StringBuilder();
        for (int i=word.length()-1; i>=0; i--) {
            result.append(word.charAt(i));
        }
        return result.toString();
    }
    /*
    Given the following String input
    String input = "   amig os cod e  "
    Write a method that transforms input into: Amigoscode
    */
    private static String transformString(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        String[] words = input.trim().split("\\s+"); //one or more spaces between words are removed.
        StringBuilder result = new StringBuilder();
        for (int i=0; i<words.length; i++) {
            if (i==0) {
                char ch = Character.toUpperCase(words[i].charAt(0));
                String firstWord = ch + words[i].substring(1);
                result.append(firstWord);
            }
            else {
                result.append(words[i]);
            }
        }
        return result.toString();
    }
    /*
    Write a method that finds the longest string in any given array.
    i.e. [] -> ""
    i.e. ["hello", "ola", "bye", "ciao"] -> hello
    i.e. ["hello", "hello", "ola", "bye", "ciao"] -> hello
    i.e. ["hello", "bingo", "ola", "bye", "ciao"] -> hello, bingo
    */
    private static String findLongest(String[] arr) {
        if (arr.length == 0) {
            return "";
        }
        String longestString = "";
        int maxLength = Integer.MIN_VALUE;
        for (String s : arr) {
            if (s != null && s.length() > maxLength) {
                longestString = s;
                maxLength = s.length();
            } else if (s != null && s.length() == maxLength && !s.equals(longestString)) {
                longestString += ", " + s;
            }
        }
        return longestString;
    }
}
