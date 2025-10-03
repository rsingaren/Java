package com.ramicode;

import java.math.BigDecimal;

public class Exercise {
    public static void main(String[] args) {
        System.out.println(RentalYield.calculateRentalYield(1_200, 350_000));
        Address homeAddress = new Address("2250 Clarendon Blvd",
                "VA",
                "USA",
                "22201",
                "Courthouse Plaza Apartments"
                );

        Car toyota = new Car("Toyota",
                "Corolla",
                2024,
                "SE",
                VehicleType.HYBRID,
                new BigDecimal("32000")
                );

        Car[] cars = {toyota};


        Person rami = new Person("Ramireddy",
                "Singareddy",
                27,
                "shoppify.rami@gmail.com",
                "P776653",
                homeAddress,
                cars
                );

        System.out.println(rami);
    }
}
