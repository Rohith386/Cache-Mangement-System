// package com.app;

// import com.cache.Cache;
// import com.manager.CacheManager;
// import com.util.DatabaseInitializer;

// import java.util.Scanner;

// public class MainApp {
//     public static void main(String[] args) {
//         // Initialize MySQL database
//         System.out.println("Initializing MySQL Database...");
//         DatabaseInitializer.initializeSchema();
//         System.out.println();
//         Scanner sc = new Scanner(System.in);
//         CacheManager manager = new CacheManager();
//         Cache cache = null;
//         System.out.println("Enter Cache Capacity: ");
//         int capacity = sc.nextInt();

//         while(true) {
//             System.out.println("\n===== CACHE MANAGEMENT SYSTEM =====");
//             System.out.println("1. Use LRU Cache");
//             System.out.println("2. Use LFU Cache");
//             System.out.println("3. Put Key-Value");
//             System.out.println("4. Get Value");
//             System.out.println("5. Display Cache");
//             System.out.println("6. Exit");
//             System.out.print("Enter Choice: ");
//             int choice = sc.nextInt();

//             switch(choice) {
//                 case 1:
//                     manager.useLRU(capacity);
//                     cache = manager.getCache();
//                     break;
//                 case 2:
//                     manager.useLFU(capacity);
//                     cache = manager.getCache();
//                     break;
//                 case 3:
//                     System.out.print("Enter Key: ");
//                     int key = sc.nextInt();
//                     System.out.print("Enter Value: ");
//                     int value = sc.nextInt();
//                     if(cache != null) cache.put(key,value);
//                     else System.out.println("Select cache first!");
//                     break;
//                 case 4:
//                     System.out.print("Enter Key: ");
//                     key = sc.nextInt();
//                     if(cache != null) {
//                         int val = cache.get(key);
//                         System.out.println("Value: " + val);
//                     } else System.out.println("Select cache first!");
//                     break;
//                 case 5:
//                     if(cache != null) cache.display();
//                     else System.out.println("Select cache first!");
//                     break;
//                 case 6:
//                     System.out.println("Exiting...");
//                     sc.close();
//                     System.exit(0);
//                 default:
//                     System.out.println("Invalid Choice!");
//             }
//         }
//     }
// }

package com.app;

import com.cache.Cache;
import com.manager.CacheManager;
import com.util.DatabaseInitializer;
import com.dao.CacheEntryDAO;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        System.out.println("Initializing MySQL Database...");
        DatabaseInitializer.initializeSchema();
        System.out.println();

        Scanner sc = new Scanner(System.in);

        CacheManager manager = new CacheManager();   
        Cache cache = null;

        // doa store the entries in db
        CacheEntryDAO entryDAO = new CacheEntryDAO();

        System.out.print("Enter Cache Capacity: ");
        int capacity = sc.nextInt();

        while (true) {
            System.out.println("\n===== CACHE MANAGEMENT SYSTEM =====");
            System.out.println("1. Use LRU Cache");
            System.out.println("2. Use LFU Cache");
            System.out.println("3. Put Key-Value");
            System.out.println("4. Get Value");
            System.out.println("5. Display Cache");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    manager.useLRU(capacity);
                    cache = manager.getCache();
                    System.out.println("LRU Cache selected");
                    break;

                case 2:
                    manager.useLFU(capacity);
                    cache = manager.getCache();
                    System.out.println("LFU Cache selected");
                    break;

                case 3:
                    System.out.print("Enter Key: ");
                    int key = sc.nextInt();
                    System.out.print("Enter Value: ");
                    int value = sc.nextInt();

                    if (cache != null) {
                        // first it stroes in the cache we selected
                        cache.put(key, value);

                        // then it stores it in db 
                        String cacheType = manager.getCacheType(); // "LRU" or "LFU"
                        entryDAO.saveOrUpdateEntry(cacheType, key, value);

                        System.out.println("Inserted into cache and database");
                    } else {
                        System.out.println("Select cache first!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Key: ");
                    key = sc.nextInt();

                    if (cache != null) {
                        int val = cache.get(key);
                        System.out.println("Value: " + val);
                        // Optional but correct: update DB on hit
                        if (val != -1) {
                            String cacheType = manager.getCacheType();
                            entryDAO.saveOrUpdateEntry(cacheType, key, val);
                        }
                    } else {
                        System.out.println("Select cache first!");
                    }
                    break;

                case 5:
                    if (cache != null) {
                        cache.display();
                    } else {
                        System.out.println("Select cache first!");
                    }
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
