package com.ramicode.enums;

public class ExerciseEight {
    public static void main(String[] args) {
        System.out.println("T Shirt Size: " + TShirtSize.M);
        for (TShirtSize size : TShirtSize.values()) {
            System.out.println(size.name().toLowerCase());
        }
    }
}
