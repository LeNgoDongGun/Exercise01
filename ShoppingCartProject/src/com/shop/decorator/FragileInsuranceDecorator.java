package com.shop.decorator;

import com.shop.composite.CartItem;

/** ConcreteDecorator: Bảo hiểm rơi vỡ (+50000đ). */
public class FragileInsuranceDecorator extends ServiceDecorator {
    private static final long FEE = 50000;

    public FragileInsuranceDecorator(CartItem wrapped) {
        super(wrapped);
    }

    @Override
    public String getName() {
        return super.getName() + " + Bảo hiểm rơi vỡ";
    }

    @Override
    public long getPrice() {
        return super.getPrice() + FEE;
    }
}
