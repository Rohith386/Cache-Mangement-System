package com.model;

public class CacheMetrics {
    private int hits;
    private int misses;
    private int evictions;

    public void recordHit() {
        hits++;
    }

    public void recordMiss() {
        misses++;
    }

    public void recordEviction() {
        evictions++;
    }

    public int getHits() {
        return hits;
    }

    public int getMisses() {
        return misses;
    }

    public int getEvictions() {
        return evictions;
    }

    public double getHitRatio() {
        int total = hits + misses;
        return total == 0 ? 0 : (double) hits / total;
    }
}
