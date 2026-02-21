package com.manager;

import com.model.CacheMetrics;

public class MetricesManager {
    private CacheMetrics metrics = new CacheMetrics();

    public void hit() {
        metrics.recordHit();
    }

    public void miss() {
        metrics.recordMiss();
    }

    public void eviction() {
        metrics.recordEviction();
    }

    public void displayMetrics() {
        System.out.println("Cache Hits     : " + metrics.getHits());
        System.out.println("Cache Misses   : " + metrics.getMisses());
        System.out.println("Evictions      : " + metrics.getEvictions());
        System.out.println("Hit Ratio      : " + metrics.getHitRatio());
    }

    public CacheMetrics getMetrics() {
        return metrics;
    }
}
