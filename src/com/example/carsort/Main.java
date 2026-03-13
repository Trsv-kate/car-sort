package com.example.carsort;

import com.example.carsort.model.Car;
import com.example.carsort.strategy.*;
import com.example.carsort.context.SortContext;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        List<Car> cars = new ArrayList<>();
        SortContext context = new SortContext();
        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        while (running) {
            System.out.println("\n--- Главное меню ---");
            System.out.println("1. Заполнить массив вручную");
            System.out.println("2. Заполнить массив случайно");
            System.out.println("3. Сортировка по мощности");
            System.out.println("4. Сортировка по модели");
            System.out.println("5. Сортировка по году");
            System.out.println("6. Even/Odd сортировка по мощности");
            System.out.println("7. Вывести массив");
            System.out.println("0. Выход");

            System.out.print("Выберите опцию: ");
            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Введите число от 0 до 7");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Сколько машин добавить? ");
                    int n = Integer.parseInt(scanner.nextLine());
                    for (int i = 0; i < n; i++) {
                        System.out.println("Машина #" + (i + 1));
                        System.out.print("Мощность: ");
                        int power = Integer.parseInt(scanner.nextLine());
                        System.out.print("Модель: ");
                        String model = scanner.nextLine();
                        System.out.print("Год: ");
                        int year = Integer.parseInt(scanner.nextLine());
                        cars.add(new Car.Builder()
                                .setPower(power)
                                .setModel(model)
                                .setYear(year)
                                .build());
                    }
                    break;

                case 2:
                    System.out.print("Сколько машин добавить случайно? ");
                    n = Integer.parseInt(scanner.nextLine());
                    Random rand = new Random();
                    for (int i = 0; i < n; i++) {
                        cars.add(new Car.Builder()
                                .setPower(rand.nextInt(500))
                                .setModel("Model" + rand.nextInt(100))
                                .setYear(2000 + rand.nextInt(24))
                                .build());
                    }
                    break;

                case 3:
                    context.setStrategy(new SortByPowerStrategy());
                    context.sort(cars);
                    System.out.println("Массив отсортирован по мощности");
                    break;

                case 4:
                    context.setStrategy(new SortByModelStrategy());
                    context.sort(cars);
                    System.out.println("Массив отсортирован по модели");
                    break;

                case 5:
                    context.setStrategy(new SortByYearStrategy());
                    context.sort(cars);
                    System.out.println("Массив отсортирован по году");
                    break;

                case 6:
                    context.setStrategy(new EvenOddSortByPowerStrategy());
                    context.sort(cars);
                    System.out.println("Even/Odd сортировка по мощности выполнена");
                    break;

                case 7:
                    System.out.println("\nТекущий массив машин:");
                    for (Car car : cars) {
                        System.out.println(car.getPower() + " | " + car.getModel() + " | " + car.getYear());
                    }
                    break;

                case 0:
                    running = false;
                    System.out.println("Выход из программы...");
                    break;

                default:
                    System.out.println("Некорректный ввод. Попробуйте снова.");
            }
        }
    }
}