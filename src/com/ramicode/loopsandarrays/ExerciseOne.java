package com.ramicode.loopsandarrays;

import java.util.Arrays;

public class ExerciseOne {
    public static void main(String[] args) {
        int[] array = new int[3];
        //print the array contents to console.
        System.out.println(Arrays.toString(array));
        //filling that array with number '4'
        Arrays.fill(array, 4);
        System.out.println(Arrays.toString(array));
        //reassign second number in array to '17'
        array[1] = 17;
        System.out.println(Arrays.toString(array));
        //declare and initialize a String array which holds the values "a", "b", "c" and "d"
        String[] alphabet = {"a", "b", "c", "d"};
        System.out.println(Arrays.toString(alphabet));
        //create a second array which is initialized using your original array
        String[] alphabet1 = alphabet;
        //change the value at index 0 of the new array to "z"
        alphabet1[0] = "z";
        System.out.println(Arrays.toString(alphabet1));
        //using your answer to Q6, create another array which is A COPY off of your original array.
        String[] alphabetCopy = Arrays.copyOf(alphabet, 4);
        //change the value at index 0 of the new array to "z"
        alphabetCopy[0] = "z";
        System.out.println(Arrays.toString(alphabetCopy));
        String[] a = {"a", "b", "c", "d"};
        //create a `for` loop which prints each item in the array
        for (int i=0; i<a.length; i++) {
            System.out.print(a[i] + " ");
        }
        //print new line.
        System.out.println();
        //create a for loop which goes from 0 to 10 and print each value.
        for (int i=0; i<=10; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        //create a for loop which goes from 10 down to 0 and print each value.
        for (int i=10; i>=0; i--) {
            System.out.print(i + " ");
        }
        System.out.println();
        // create an array. Remember to manually set the size
        // create a for loop which goes from 0 to 10, adding each value to an array
        // print our array
        int[] numbers = new int[11];
        for (int i=0; i<numbers.length; i++) {
            numbers[i]=i;
        }
        System.out.println(Arrays.toString(numbers));
        // create an array of n numbers
        // create a sum variable
        // create a loop
        // add each item to the sum value
        // outside the loop print the total sum
        int[] sample = {5,23,4,1,2};
        int sum = 0;
        for (int num : sample) {
            sum += num;
        }
        System.out.println(sum);
        // create a for loop which goes through each string in our array
        // make each word uppercase
        // assign the value in the array to the uppercase string
        // print our resulting array
        String[] words = {"i", "sure", "do", "love", "bees"};
        for (int i=0; i<words.length; i++) {
            words[i] = words[i].toUpperCase();
        }
        System.out.println(Arrays.toString(words));
        words = new String[]{"i", "sure", "do", "love", "bees"};
        // create a for loop which goes through each string in our array
        // grab the first letter of our word
        // capitalise the first letter
        // add the capitalised letter to the rest of the provided word
        // assign the value to an array
        // print our resulting array
        for (int i=0; i<words.length; i++) {
            char first = Character.toUpperCase(words[i].charAt(0));
            words[i] = first + words[i].substring(1);
        }
        System.out.println(Arrays.toString(words));
        /*Write a program that reverses an array of Strings
        String[] content = {"you", "are", "how", "hello"}
        Output should be: hello how are you?. Note question mark at the end*/
        String[] content = {"you", "are", "how", "hello"};
        for (int i=content.length-1; i>=0; i--){
            if (i!=0) {
                System.out.print(content[i] + " ");
            }
            else {
                System.out.print(content[i]+"?");
            }
        }
        System.out.println();
        //Write a program that adds total amount for this string "0.90, 1.00, 9.00, 8.78, 0.01".
        String input = "0.90, 1.00, 9.00, 8.78, 0.01";
        double result = 0;
        String[] numberStrings = input.split(". ");
        for (String s : numberStrings) {
            result += Double.parseDouble(s);
        }
        System.out.println(result);
        /*
        Write a program that takes arguments from the program args and loops through args and prints each item in args
        Compile using: javac and run using: java
        i.e. javac Exercise5.java | java Exercise5 foo bar baz
        */
        for (String arg : args) {
            System.out.print(arg + " ");
        }









    }
}
