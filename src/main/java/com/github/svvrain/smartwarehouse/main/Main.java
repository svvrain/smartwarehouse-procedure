package com.github.svvrain.smartwarehouse.main;

import com.github.svvrain.smartwarehouse.logic.Product;
import com.github.svvrain.smartwarehouse.logic.Truck;
import com.github.svvrain.smartwarehouse.logic.Warehouse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.InputMismatchException;
import java.util.Scanner;


public class Main {
    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public void receive(Scanner sc, Warehouse w) {
        System.out.println("Выберите действие (1-4)");
        System.out.println("1. Введите название товара");
        System.out.println("2. Введите вес товара");
        System.out.println("3. Создать еще товар");
        System.out.println("4. Сохранить и выйти");

        Product tovar1 = new Product("", 0);

        boolean flag3 = true;
        boolean flag = true;
        while (flag) {
            System.out.println("Выберите действие (1-4)");
            try {
                if (!sc.hasNextInt())
                    throw new InputMismatchException();
                else {
                    int n = sc.nextInt();
                    sc.nextLine();
                    switch (n) {
                        case 1: {
                            System.out.println("Input name");
                            tovar1.setName(sc.nextLine());
                            break;
                        }

                        case 2: {

                            System.out.println("Input weight");
                            tovar1.setWeight(sc.nextDouble());
                            sc.nextLine();
                            if (tovar1.getName() != "")
                                w.inventory.add(tovar1);
                            else {
                                System.out.println("Вы не назвали товар, сначала дайте ему имя!");
                                log.warn("Вы не назвали товар, сначала дайте ему имя!");
                            }
                            break;
                        }

                        case 3: {
                            boolean process = true;
                            while (process) {
                                Product newProduct = new Product("", 0);
                                System.out.println("Input name");
                                newProduct.setName(sc.nextLine());
                                System.out.println("Input weight");
                                newProduct.setWeight(sc.nextDouble());
                                sc.nextLine();
                                w.inventory.add(newProduct);
                                System.out.println("Если еще то нажмите 1, иначе 0");
                                int choice = sc.nextInt();
                                sc.nextLine();
                                if (choice != 1)
                                    process = false;

                            }
                            break;
                        }

                        case 4: {
                            //w.inventory.add(tovar1);
                            flag = false;
                            break;
                        }

                        default: {
                            System.out.println("\nТакого пункта нет\n");
                            log.warn("Такого пункта нет");
                        }
                    }


                }
            } catch (InputMismatchException e) {
                System.out.println(e);
                System.out.println("ОШИБКА: введите цифру из меню!");
                log.error("ОШИБКА: введите цифру из меню!");
                sc.nextLine();
            }


        }
    }

    public void show(Warehouse w) {
        System.out.println("Имеется в наличии ");
        w.showProducts();
    }

    public void exit() {
        log.info("EXIT");
        System.exit(0);
    }

    public static void main(String[] args) {
        Main m = new Main();
        log.info("Система управления складом запущена. Инициализация...");
        Scanner sc = new Scanner(System.in);
        Warehouse wr = new Warehouse();
        Truck truck = new Truck();
        boolean flag = true;

        while (flag) {
            System.out.println("**********************************************");
            System.out.println("СИСТЕМА УПРАВЛЕНИЯ СКЛАДОМ");
            System.out.println("**********************************************");
            System.out.println("1. [Приемка] Добавить товар на склад");
            System.out.println("2. [Инвентарь] Показать список всех товаров");
            System.out.println("3. [Отгрузка] Загрузить товар в машину");
            System.out.println("4. [Списание] Удалить товар (брак)");
            System.out.println("0. [Выход] Завершить работу");
            System.out.println("Выберите действие (0-4)");
            System.out.println("**********************************************");

            try {
                if (!sc.hasNextInt()) {
                    throw new InputMismatchException();
                } else {
                    //if (sc.hasNextInt()) {
                        int n = sc.nextInt();
                        sc.nextLine();
                        switch (n) {

                            case 0:
                                m.exit();
                                break;

                            case 1:
                                m.receive(sc, wr);
                                break;

                            case 2:
                                m.show(wr);
                                break;

                            case 3:
                                truck.LoadCapacity(sc, wr);
                                break;

                            case 4:
                                wr.writedown(sc);
                                break;

                            default: {
                                System.out.println("\nТакого пункта нет\n");
                                log.warn("Такого пункта нет");
                            }
                        }

                }

            } catch (InputMismatchException e) {
                System.out.println(e);
                System.out.println("ОШИБКА: введите цифру из меню!");
                log.error("ОШИБКА: введите цифру из меню!");
                sc.nextLine();
            }
        }

    }
}