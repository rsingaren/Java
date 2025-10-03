package com.ramicode;

public class RentalYield {
    public static double calculateRentalYield(double incomePerMonth, double costOfPurchase) {
        return (incomePerMonth*12 / costOfPurchase)*100;
    }
}
