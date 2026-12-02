package com.shop.iterator;

import com.shop.composite.CartItem;

/** Iterator: giao diện duyệt các phần tử trong giỏ hàng. */
public interface CartIterator {
    boolean hasNext();

    CartItem next();
}
