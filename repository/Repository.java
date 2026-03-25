package com.example.week11.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Repository<T> {

    protected final List<T> items;

    public Repository() {
        items = new ArrayList<>();
    }

    public List<T> getAll() {
        return items;
    }

    public void add(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        items.add(item);
    }

    public List<T> filter(Predicate<T> predicate) {
        List<T> filteredItems = new ArrayList<>();
        for (T item : items) {
            if (predicate.test(item)) {
                filteredItems.add(item);
            }
        }
        return filteredItems;
    }
}