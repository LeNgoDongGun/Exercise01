package com.shop.iterator;

import com.shop.composite.CartItem;
import java.util.List;
import java.util.NoSuchElementException;

/** ConcreteIterator: duyệt giỏ hàng lưu bằng List. */
public class CartListIterator implements CartIterator {
    private final List<CartItem> items;
    private int position = 0;

    public CartListIterator(List<CartItem> items) {
        this.items = items;
    }

    @Override
    public boolean hasNext() {
        return position < items.size();
    }

    @Override
    public CartItem next() {
        if (!hasNext()) {
            throw new NoSuchElementException("Không còn phần tử trong giỏ hàng");
        }
        return items.get(position++);
    }
}
