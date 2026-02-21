package com.dao;

import com.model.CacheMetrics;
import com.util.DBConnection;
import java.sql.*;

public class MetricsDAO {

    public void saveMetrics(String cacheType, CacheMetrics metrics) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO cache_metrics(cache_type, hits, misses, evictions, recorded_at) VALUES (?,?,?,?,NOW())"
            );
            ps.setString(1, cacheType);
            ps.setInt(2, metrics.getHits());
            ps.setInt(3, metrics.getMisses());
            ps.setInt(4, metrics.getEvictions());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
