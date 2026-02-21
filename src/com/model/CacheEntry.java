package com.model;

public class CacheEntry {
    private int key;
    private int value;
    private int frequency;

    public CacheEntry(int key, int value) {
        this.key = key;
        this.value = value;
        this.frequency = 1;
    }

    public int getKey() { return key; }
    public int getValue() { return value; }
    public int getFrequency() { return frequency; }
    public void incrementFrequency() { frequency++; }
    public void setValue(int value) { this.value = value; }
}
