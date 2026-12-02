package com.shop.strategy;

/** ConcreteStrategy: giảm trực tiếp số tiền cố định cho đơn từ mức tối thiểu. */
public class FixedAmountDiscount implements DiscountStrategy {
    private final long amount;
    private final long minOrderValue;

    public FixedAmountDiscount(long amount, long minOrderValue) {
        this.amount = amount;
        this.minOrderValue = minOrderValue;
    }

    @Override
    public long calculateFinalAmount(long total) {
        if (total < minOrderValue) {
            return total;
        }
        return Math.max(0, total - amount);
    }
}
