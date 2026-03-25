package com.example.week11.data;

import java.util.ArrayList;
import java.util.List;

public class DataProvider<T> {

    private final List<T> items;

    public DataProvider() {
        items = new ArrayList<>();
    }

    public void addItem(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        items.add(item);
    }

    public List<T> getItems() {
        return items;
    }
}