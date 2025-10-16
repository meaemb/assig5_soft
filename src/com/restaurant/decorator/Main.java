package com.restaurant.decorator;

public class Main {
    public static void main(String[] args) {
        Pizza order = new Olives(new Cheese(new BasicPizza()));
        System.out.println(order.getDescription());
        System.out.println(order.getCost());
    }
}
