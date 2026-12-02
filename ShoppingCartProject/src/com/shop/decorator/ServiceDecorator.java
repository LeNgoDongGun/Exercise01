package com.shop.decorator;

import com.shop.composite.CartItem;

/** Decorator: bọc một CartItem và bổ sung dịch vụ. */
public abstract class ServiceDecorator implements CartItem {
    protected final CartItem wrapped;

    protected ServiceDecorator(CartItem wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public String getName() {
        return wrapped.getName();
    }

    @Override
    public long getPrice() {
        return wrapped.getPrice();
    }
}
