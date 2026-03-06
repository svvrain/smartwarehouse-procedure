package com.github.svvrain.smartwarehouse.logic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Product {

    private String name;
    private double weight;
    private static final Logger log = LoggerFactory.getLogger(Product.class);

    public Product(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        if (weight > 0)
            this.weight = weight;
        else {
            System.out.println("Ошибка: Вес должен быть положительным");
            log.error("Ошибка: Вес должен быть положительным");
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", weight=" + weight +
                '}';
    }


}
