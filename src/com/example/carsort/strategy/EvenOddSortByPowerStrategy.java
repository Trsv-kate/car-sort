package com.example.carsort.strategy;

import com.example.carsort.model.Car;
import java.util.ArrayList;
import java.util.List;

public class EvenOddSortByPowerStrategy implements SortStrategy {

    @Override
    public void sort(List<Car> cars) {
        // Сортируем только четные мощности, не трогая нечетные
        List<Car> evenCars = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPower() % 2 == 0) evenCars.add(car);
        }

        // Пузырьковая сортировка по мощности для четных
        for (int i = 0; i < evenCars.size() - 1; i++) {
            for (int j = 0; j < evenCars.size() - i - 1; j++) {
                if (evenCars.get(j).getPower() > evenCars.get(j + 1).getPower()) {
                    Car temp = evenCars.get(j);
                    evenCars.set(j, evenCars.get(j + 1));
                    evenCars.set(j + 1, temp);
                }
            }
        }

        // Вставляем обратно в исходную коллекцию на позиции четных
        int index = 0;
        for (int i = 0; i < cars.size(); i++) {
            if (cars.get(i).getPower() % 2 == 0) {
                cars.set(i, evenCars.get(index));
                index++;
            }
        }
    }
}