CREATE DATABASE cache_system;
USE cache_system;

CREATE TABLE cache_entries (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cache_type VARCHAR(10),
    cache_key INT,
    cache_value INT,
    frequency INT,
    last_accessed TIMESTAMP
);

CREATE TABLE cache_logs (
    log_id INT AUTO_INCREMENT PRIMARY KEY,
    cache_type VARCHAR(10),
    evicted_key INT,
    reason VARCHAR(50),
    evicted_at TIMESTAMP
);

CREATE TABLE cache_metrics (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cache_type VARCHAR(10),
    hits INT,
    misses INT,
    evictions INT,
    recorded_at TIMESTAMP
);
