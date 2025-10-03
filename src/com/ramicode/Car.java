package com.ramicode;

import java.math.BigDecimal;
import java.util.Objects;

public class Car {
    private String make;
    private String model;
    private int year;
    private String trim;
    private VehicleType vehicleType;
    private BigDecimal price;

    public Car(String make, String model, int year, String trim, VehicleType vehicleType, BigDecimal price) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.trim = trim;
        this.vehicleType = vehicleType;
        this.price = price;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public String getTrim() {
        return trim;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setTrim(String trim) {
        this.trim = trim;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Car{" +
                "make='" + make + '\'' +
                ", model='" + model + '\'' +
                ", year=" + year +
                ", trim='" + trim + '\'' +
                ", vehicleType=" + vehicleType +
                ", price=" + price +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return year == car.year && Objects.equals(make, car.make) && Objects.equals(model, car.model) && Objects.equals(trim, car.trim) && vehicleType == car.vehicleType && Objects.equals(price, car.price);
    }

    @Override
    public int hashCode() {
        return Objects.hash(make, model, year, trim, vehicleType, price);
    }
}

