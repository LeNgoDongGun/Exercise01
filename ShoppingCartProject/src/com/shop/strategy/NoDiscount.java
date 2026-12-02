package com.shop.strategy;

/** ConcreteStrategy: không giảm giá. */
public class NoDiscount implements DiscountStrategy {
    @Override
    public long calculateFinalAmount(long total) {
        return total;
    }
}
