package com.github.svvrain.smartwarehouse.logic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Truck {
    private double maxCapacity;
    private double currentWeight;
    private static final Logger log = LoggerFactory.getLogger(Truck.class);


    public void LoadCapacity(Scanner s, Warehouse w) {
        currentWeight = 0;
        System.out.println("Какая грузоподъемность машины, или нажмите '0' для выхода");
        try {
            if (!s.hasNextDouble()) {
                throw new InputMismatchException();
            } else {
                double d = s.nextDouble();
                s.nextLine();         //nextLine()   вот эти будут драться между собой
                if (d == 0)
                    return;
                else {
                    maxCapacity = d;
                }
            }
        } catch (InputMismatchException e) {
            System.out.println(e);
        }

        //nextLine()   вот эти будут драться между собой

        ArrayList<Integer> uploadProduct = new ArrayList<>();

        int count = 0;
        for (int i = 0; i < w.inventory.size(); i++) {
            if ((currentWeight + w.inventory.get(i).getWeight()) <= maxCapacity) {
                currentWeight += w.inventory.get(i).getWeight();
                uploadProduct.add(i);
            } else continue;

        }
        for (int i = uploadProduct.size(); i > 0; i--) {
            int n = uploadProduct.get(i - 1);
            System.out.println("Были погруженны и удалены со склада товары с индексом " + w.inventory.get(n));
            log.info("Были погруженны и удалены со склада товары с индексом {}", w.inventory.get(n));

            w.inventory.remove(n);
        }


        System.out.println("Текущий вес загруженной машины = " + currentWeight);
        log.info("Отгрузка завершена. Машина загружена на {} кг.", currentWeight);
    }
}
