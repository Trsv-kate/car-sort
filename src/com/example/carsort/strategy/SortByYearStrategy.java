package com.example.carsort.strategy;

import com.example.carsort.model.Car;
import java.util.List;

public class SortByYearStrategy implements SortStrategy {

    @Override
    public void sort(List<Car> cars) {
        for (int i = 0; i < cars.size() - 1; i++) {
            for (int j = 0; j < cars.size() - i - 1; j++) {
                if (cars.get(j).getYear() > cars.get(j + 1).getYear()) {
                    Car temp = cars.get(j);
                    cars.set(j, cars.get(j + 1));
                    cars.set(j + 1, temp);
                }
            }
        }
    }
}