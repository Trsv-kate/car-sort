package com.example.carsort.strategy;

import com.example.carsort.model.Car;
import java.util.List;

public class SortByModelStrategy implements SortStrategy {

    @Override
    public void sort(List<Car> cars) {
        for (int i = 0; i < cars.size() - 1; i++) {
            for (int j = 0; j < cars.size() - i - 1; j++) {
                if (cars.get(j).getModel().compareTo(cars.get(j + 1).getModel()) > 0) {
                    Car temp = cars.get(j);
                    cars.set(j, cars.get(j + 1));
                    cars.set(j + 1, temp);
                }
            }
        }
    }
}