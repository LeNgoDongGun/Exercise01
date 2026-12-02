package com.shop.composite;

/** Component (Composite) / Component (Decorator): giao diện chung cho mọi phần tử có giá. */
public interface CartItem {
    String getName();

    long getPrice();
}
