package com.cache;

import com.model.CacheEntry;

import java.util.*;

public class LFUCache implements Cache {
    private int capacity;
    private int minFreq;
    private Map<Integer, CacheEntry> keyMap;
    private Map<Integer, LinkedHashSet<Integer>> freqMap;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        keyMap = new HashMap<>();
        freqMap = new HashMap<>();
        minFreq = 0;
    }

    @Override
    public int get(int key) {
        if (!keyMap.containsKey(key)) return -1;
        CacheEntry entry = keyMap.get(key);
        updateFrequency(entry);
        return entry.getValue();
    }

    @Override
    public void put(int key, int value) {
        if (capacity == 0) return;
        if (keyMap.containsKey(key)) {
            CacheEntry entry = keyMap.get(key);
            entry.setValue(value);
            updateFrequency(entry);
        } else {
            if (keyMap.size() == capacity) {
                LinkedHashSet<Integer> set = freqMap.get(minFreq);
                int evictKey = set.iterator().next();
                set.remove(evictKey);
                if (set.isEmpty()) freqMap.remove(minFreq);
                keyMap.remove(evictKey);
                System.out.println("Evicted LFU Key: " + evictKey);
            }
            CacheEntry entry = new CacheEntry(key,value);
            keyMap.put(key, entry);
            freqMap.computeIfAbsent(1, k -> new LinkedHashSet<>()).add(key);
            minFreq = 1;
        }
    }

    @Override
    public void display() {
        System.out.println("LFU Cache State:");
        for(Map.Entry<Integer, CacheEntry> e: keyMap.entrySet()) {
            System.out.print("[" + e.getKey() + ":" + e.getValue().getValue() + "(" + e.getValue().getFrequency() + ")] ");
        }
        System.out.println();
    }

    private void updateFrequency(CacheEntry entry) {
        int freq = entry.getFrequency();
        freqMap.get(freq).remove(entry.getKey());
        if (freqMap.get(freq).isEmpty()) {
            freqMap.remove(freq);
            if (minFreq == freq) minFreq++;
        }
        entry.incrementFrequency();
        freqMap.computeIfAbsent(entry.getFrequency(), k -> new LinkedHashSet<>()).add(entry.getKey());
    }
}
