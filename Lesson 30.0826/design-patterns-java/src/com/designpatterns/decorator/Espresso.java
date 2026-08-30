package com.designpatterns.decorator;

public class Espresso implements Beverage {
    @Override
    public String getDescription() { return "Эспрессо"; }
    @Override
    public double getCost() { return 150.0; }
}