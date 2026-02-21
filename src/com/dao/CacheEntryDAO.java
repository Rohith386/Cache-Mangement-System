package com.dao;

import com.util.DBConnection;
import java.sql.*;

public class CacheEntryDAO {

    
public void saveOrUpdateEntry(String cacheType, int key, int value) {

    String sql =
        "INSERT INTO cache_entries " +
        "(cache_type, cache_key, cache_value, frequency, last_accessed) " +
        "VALUES (?, ?, ?, 1, CURRENT_TIMESTAMP) " +
        "ON DUPLICATE KEY UPDATE " +
        "cache_value = VALUES(cache_value), " +
        "frequency = frequency + 1, " +
        "last_accessed = CURRENT_TIMESTAMP";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        System.out.println("DAO CALLED: " + cacheType + " " + key + " " + value);
        System.out.println("Connected DB = " + con.getCatalog());

        ps.setString(1, cacheType);
        ps.setInt(2, key);
        ps.setInt(3, value);

        ps.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

}
