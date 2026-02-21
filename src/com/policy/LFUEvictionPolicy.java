package com.policy;

public class LFUEvictionPolicy implements EvictionPolicy {

    @Override
    public void onEvict(int key) {
        System.out.println("LFU Eviction Policy triggered for key: " + key);
    }
}
