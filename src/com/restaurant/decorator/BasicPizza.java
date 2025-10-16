package com.restaurant.decorator;

public class BasicPizza implements Pizza {
    public String getDescription() {
        return "Basic Pizza";
    }
    public double getCost() {
        return 2000;
    }
}
