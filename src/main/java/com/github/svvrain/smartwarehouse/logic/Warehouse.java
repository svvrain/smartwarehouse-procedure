package com.github.svvrain.smartwarehouse.logic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Scanner;

public class Warehouse {
    public ArrayList<Product> inventory = new ArrayList<>();
    private static final Logger log = LoggerFactory.getLogger(Warehouse.class);

    {
        inventory.add(new Product("initialProduct_1", 80));
        inventory.add(new Product("initialProduct_2", 30));
        inventory.add(new Product("initialProduct_3", 15));
        inventory.add(new Product("initialProduct_4", 3));
        inventory.add(new Product("initialProduct_5", 50));
    }

    public void showProducts() {
        if (inventory.isEmpty()) {
            System.out.println("На складе пусто");
            log.warn("На складе пусто");
        }
        else {
            double sum = 0;
            for (Product p : inventory) {
                System.out.println(p);
                sum += p.getWeight();
            }
            System.out.println("ИТОГО на складе: " + sum + " кг");
            log.info("ИТОГО на складе: {} кг",sum);

        }
    }

    public void deleteProduct(int x) {
        inventory.remove(x);
    }

    public void writedown(Scanner s) {
        boolean flag = true;
        while (flag) {
            if (inventory.isEmpty()) {
                System.out.println("Товаров нет");
                log.warn("Товаров нет");
            }
            else
                for (int i = 0; i < inventory.size(); i++) {
                    System.out.println("" + (i + 1) + ". " + inventory.get(i));
                }

            System.out.println("Введите индекс товара для удаления, или любую букву чтобы выйти\n");
            if (s.hasNextInt()) {

                int x = s.nextInt();
                s.nextLine();

                if (!inventory.isEmpty() && (inventory.size() > x - 1 && x > 0))
                    inventory.remove(x - 1);
                else {
                    System.out.println("Нечего удалять, или вы ввели несуществующий индекс");
                    log.warn("Нечего удалять, или вы ввели несуществующий индекс");
                }
            } else {
                flag = false;
                s.nextLine();
            }

        }


    }
}
