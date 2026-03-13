package com.example.carsort.context;

import com.example.carsort.model.Car;
import com.example.carsort.strategy.SortStrategy;
import java.util.List;

public class SortContext {

    private SortStrategy strategy;

    public void setStrategy(SortStrategy strategy) {
        this.strategy = strategy;
    }

    public void sort(List<Car> cars) {
        strategy.sort(cars);
    }
}