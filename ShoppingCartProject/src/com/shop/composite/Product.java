package com.shop.composite;

/** Leaf: sản phẩm đơn lẻ. */
public class Product implements CartItem {
    private final String name;
    private final long price;

    public Product(String name, long price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getPrice() {
        return price;
    }
}
