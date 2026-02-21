package com.policy;

public class LRUEvictionPolicy implements EvictionPolicy {

    @Override
    public void onEvict(int key) {
        System.out.println("LRU Eviction Policy triggered for key: " + key);
    }
}
