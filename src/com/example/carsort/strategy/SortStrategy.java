package com.example.carsort.strategy;

import com.example.carsort.model.Car;
import java.util.List;

public interface SortStrategy {
    void sort(List<Car> cars);
}