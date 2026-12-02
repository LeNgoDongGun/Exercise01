package com.shop.strategy;

import com.shop.composite.CartItem;

/** Context: thanh toán, có thể đổi chiến lược giảm giá lúc runtime. */
public class Checkout {
    private DiscountStrategy discountStrategy = new NoDiscount();

    public void setDiscountStrategy(DiscountStrategy strategy) {
        this.discountStrategy = strategy;
    }

    public long pay(CartItem order) {
        return discountStrategy.calculateFinalAmount(order.getPrice());
    }
}
