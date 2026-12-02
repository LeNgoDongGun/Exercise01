package com.shop.strategy;

/** ConcreteStrategy: giảm theo phần trăm. */
public class PercentageDiscount implements DiscountStrategy {
    private final int percent;

    public PercentageDiscount(int percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Phần trăm phải trong khoảng 0-100");
        }
        this.percent = percent;
    }

    @Override
    public long calculateFinalAmount(long total) {
        return total - total * percent / 100;
    }
}
