package com.shop.composite;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Composite: gói combo, có thể chứa Product hoặc Combo khác (lồng nhiều cấp). */
public class Combo implements CartItem {
    private final String name;
    private final List<CartItem> children = new ArrayList<>();

    public Combo(String name) {
        this.name = name;
    }

    public void add(CartItem item) {
        children.add(item);
    }

    public List<CartItem> getChildren() {
        return Collections.unmodifiableList(children);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getPrice() {
        long total = 0;
        for (CartItem child : children) {
            total += child.getPrice();
        }
        return total;
    }
}
