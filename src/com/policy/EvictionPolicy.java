package com.policy;

public interface EvictionPolicy {
    void onEvict(int key);
}
