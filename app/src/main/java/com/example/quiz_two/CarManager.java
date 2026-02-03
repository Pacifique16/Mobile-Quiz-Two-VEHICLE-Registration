package com.example.quiz_two;

import java.util.ArrayList;
import java.util.List;

public class CarManager {
    private static CarManager instance;
    private List<Car> cars;

    private CarManager() {
        cars = new ArrayList<>();
    }

    public static CarManager getInstance() {
        if (instance == null) {
            instance = new CarManager();
        }
        return instance;
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    public List<Car> getCars() {
        return new ArrayList<>(cars);
    }
}