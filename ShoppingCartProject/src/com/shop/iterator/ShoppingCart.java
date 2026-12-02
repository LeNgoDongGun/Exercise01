package com.shop.iterator;

import com.shop.composite.CartItem;
import java.util.ArrayList;
import java.util.List;

/**
 * ConcreteAggregate (Iterator) và ConcreteComponent (Decorator).
 * Không chứa logic giảm giá hay dịch vụ bổ sung.
 */
public class ShoppingCart implements CartAggregate, CartItem {
    private final List<CartItem> items = new ArrayList<>();

    public void add(CartItem item) {
        items.add(item);
    }

    @Override
    public CartIterator createIterator() {
        return new CartListIterator(items);
    }

    @Override
    public String getName() {
        return "Đơn hàng";
    }

    @Override
    public long getPrice() {
        long total = 0;
        for (CartItem item : items) {
            total += item.getPrice();
        }
        return total;
    }
}
