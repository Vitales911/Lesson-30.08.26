package com.designpatterns.strategy;

public class ShoppingCart {
    private DiscountStrategy discountStrategy;

    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public double calculateTotal(double price) {
        if (discountStrategy == null) {
            throw new IllegalStateException("Стратегия скидок не установлена");
        }
        return discountStrategy.applyDiscount(price);
    }
}