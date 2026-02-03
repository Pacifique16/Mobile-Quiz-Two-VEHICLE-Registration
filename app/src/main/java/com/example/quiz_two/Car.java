package com.example.quiz_two;

import java.io.Serializable;

public class Car implements Serializable {
    private String color;
    private String brand;
    private String plateNo;

    public Car(String color, String brand, String plateNo) {
        this.color = color;
        this.brand = brand;
        this.plateNo = plateNo;
    }

    public String getColor() { return color; }
    public String getBrand() { return brand; }
    public String getPlateNo() { return plateNo; }

    @Override
    public String toString() {
        return brand + " (" + color + ") - " + plateNo;
    }
}