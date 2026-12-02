package com.shop.decorator;

import com.shop.composite.CartItem;

/** ConcreteDecorator: Gói quà (+20000đ). */
public class GiftWrapDecorator extends ServiceDecorator {
    private static final long FEE = 20000;

    public GiftWrapDecorator(CartItem wrapped) {
        super(wrapped);
    }

    @Override
    public String getName() {
        return super.getName() + " + Gói quà";
    }

    @Override
    public long getPrice() {
        return super.getPrice() + FEE;
    }
}
