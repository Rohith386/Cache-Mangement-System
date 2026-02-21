package com.manager;

import com.cache.Cache;
import com.cache.LFUCache;
import com.cache.LRUCache;

public class CacheManager {

   private Cache currentCache;
   private String cacheType; // 

   public CacheManager() {
   }

   public void useLRU(int capacity) {
      this.currentCache = new LRUCache(capacity);
      this.cacheType = "LRU";                 
      System.out.println("LRU Cache Selected");
   }

   public void useLFU(int capacity) {
      this.currentCache = new LFUCache(capacity);
      this.cacheType = "LFU";                 
      System.out.println("LFU Cache Selected");
   }

   public Cache getCache() {
      return this.currentCache;
   }

   public String getCacheType() {
      return this.cacheType;
   }
}
