package com.shop.iterator;

/** Aggregate: giao diện tạo Iterator. */
public interface CartAggregate {
    CartIterator createIterator();
}
