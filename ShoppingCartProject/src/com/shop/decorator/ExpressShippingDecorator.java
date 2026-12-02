package com.shop.decorator;

import com.shop.composite.CartItem;

/** ConcreteDecorator: Giao hàng hỏa tốc (+30000đ). */
public class ExpressShippingDecorator extends ServiceDecorator {
    private static final long FEE = 30000;

    public ExpressShippingDecorator(CartItem wrapped) {
        super(wrapped);
    }

    @Override
    public String getName() {
        return super.getName() + " + Giao hàng hỏa tốc";
    }

    @Override
    public long getPrice() {
        return super.getPrice() + FEE;
    }
}
