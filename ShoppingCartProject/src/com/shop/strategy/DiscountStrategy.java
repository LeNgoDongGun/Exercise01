package com.shop.strategy;

/** Strategy: thuật toán tính số tiền phải thanh toán sau giảm giá. */
public interface DiscountStrategy {
    long calculateFinalAmount(long total);
}
