package com.cache;

public interface Cache {
    int get(int key);
    void put(int key, int value);
    void display();
}
