package com.designpatterns.decorator;

public class MilkDecorator extends BeverageDecorator {
    public MilkDecorator(Beverage beverage) { super(beverage); }

    @Override
    public String getDescription() { return beverage.getDescription() + ", Молоко"; }
    @Override
    public double getCost() { return beverage.getCost() + 40.0; }
}