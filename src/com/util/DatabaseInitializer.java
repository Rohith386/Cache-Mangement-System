package com.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Map;

public class DatabaseInitializer {

    /**
     * Initializes database schema: creates required tables.
     */
    public static void initializeSchema() {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            conn.setAutoCommit(true);

            // 1️⃣ Table: cache_entries
            String createEntriesTable = "CREATE TABLE IF NOT EXISTS cache_entries (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "cache_type VARCHAR(10)," +
                    "cache_key INT," +
                    "cache_value INT," +
                    "frequency INT," +
                    "last_accessed TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                    "UNIQUE KEY unique_entry (cache_type, cache_key)" + // ensures no duplicates
                    ")";
            stmt.execute(createEntriesTable);
            System.out.println("Table 'cache_entries' ready");

            // 2️⃣ Table: cache_logs
            String createLogsTable = "CREATE TABLE IF NOT EXISTS cache_logs (" +
                    "log_id INT AUTO_INCREMENT PRIMARY KEY," +
                    "cache_type VARCHAR(10)," +
                    "evicted_key INT," +
                    "reason VARCHAR(50)," +
                    "evicted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                    ")";
            stmt.execute(createLogsTable);
            System.out.println("Table 'cache_logs' ready");

            // 3️⃣ Table: cache_metrics
            String createMetricsTable = "CREATE TABLE IF NOT EXISTS cache_metrics (" +
                    "cache_type VARCHAR(10) PRIMARY KEY," +
                    "hits INT DEFAULT 0," +
                    "misses INT DEFAULT 0," +
                    "evictions INT DEFAULT 0," +
                    "recorded_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                    ")";
            stmt.execute(createMetricsTable);
            System.out.println("Table 'cache_metrics' ready");

        } catch (SQLException e) {
            System.err.println("Error initializing database schema: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Inserts cache entries from a Cache object (passed as Map) into the database.
     * @param cacheType "LRU" or "LFU"
     * @param cacheEntries Map of key-value pairs in cache
     */
    public static void insertCacheData(String cacheType, Map<Integer, Integer> cacheEntries) {
        if (cacheEntries == null || cacheEntries.isEmpty()) {
            System.out.println("No cache entries to insert for " + cacheType);
            return;
        }

        String sql = "INSERT INTO cache_entries (cache_type, cache_key, cache_value, frequency) " +
                     "VALUES (?, ?, ?, ?) " +
                     "ON DUPLICATE KEY UPDATE cache_value = ?, frequency = frequency + 1";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            for (Map.Entry<Integer, Integer> entry : cacheEntries.entrySet()) {
                pstmt.setString(1, cacheType);
                pstmt.setInt(2, entry.getKey());
                pstmt.setInt(3, entry.getValue());
                pstmt.setInt(4, 1); // frequency starts at 1 for new entry
                pstmt.setInt(5, entry.getValue()); // for duplicate, update value
                pstmt.addBatch();
            }

            pstmt.executeBatch();
            System.out.println("Cache data inserted/updated for " + cacheType);

        } catch (SQLException e) {
            System.err.println("Error inserting cache data: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Optional main method for testing DBInitializer independently.
     */
    public static void main(String[] args) {
        initializeSchema();
        DBConnection.closeConnection();
    }
}
