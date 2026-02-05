package com.example.quiz_two;

import java.io.Serializable;

public class Car implements Serializable {
    private String regNo;
    private String color;
    private String brand;
    private String plateNo;

    public Car(String regNo, String color, String brand, String plateNo) {
        this.regNo = regNo;
        this.color = color;
        this.brand = brand;
        this.plateNo = plateNo;
    }

    public String getRegNo() { return regNo; }
    public String getColor() { return color; }
    public String getBrand() { return brand; }
    public String getPlateNo() { return plateNo; }

    @Override
    public String toString() {
        return brand + " (" + color + ") - " + plateNo;
    }
}