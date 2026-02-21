# Cache Management System - MySQL Setup Guide

## Prerequisites
- MySQL Server (5.7 or higher)
- MySQL JDBC Driver (included: mysql-connector-j-9.5.0)
- Java 8 or higher

## Setup Instructions

### 1. Install MySQL Server
Download and install MySQL from: https://dev.mysql.com/downloads/mysql/

### 2. Create MySQL User (Optional)
If you want to use a different user than 'root', run:
```sql
CREATE USER 'cache_user'@'localhost' IDENTIFIED BY 'your_password';
GRANT ALL PRIVILEGES ON cache_system.* TO 'cache_user'@'localhost';
FLUSH PRIVILEGES;
```

### 3. Update Database Credentials
Edit the configuration in `src/com/util/DBConnection.java`:
```java
private static final String USER = "root";
private static final String PASS = "password";
```

Or update `src/com/resources/db.properties`:
```properties
db.user=root
db.password=password
```

### 4. Run the Application
The application will automatically:
- Create the database `cache_system` (if it doesn't exist)
- Create all required tables:
  - `cache_entries` - Stores cache key-value pairs
  - `cache_logs` - Stores eviction logs
  - `cache_metrics` - Stores performance metrics

When you start MainApp.java, you'll see:
```
Initializing MySQL Database...
Database 'cache_system' ready
Table 'cache_entries' ready
Table 'cache_logs' ready
Table 'cache_metrics' ready
Database initialization completed successfully!
```

## Database Schema

### cache_entries
| Column | Type | Description |
|--------|------|-------------|
| id | INT | Primary Key |
| cache_type | VARCHAR(10) | LRU or LFU |
| cache_key | INT | Key stored in cache |
| cache_value | INT | Value stored in cache |
| frequency | INT | Access frequency (for LFU) |
| last_accessed | TIMESTAMP | Last access time |

### cache_logs
| Column | Type | Description |
|--------|------|-------------|
| log_id | INT | Primary Key |
| cache_type | VARCHAR(10) | LRU or LFU |
| evicted_key | INT | Key that was evicted |
| reason | VARCHAR(50) | Reason for eviction |
| evicted_at | TIMESTAMP | Eviction timestamp |

### cache_metrics
| Column | Type | Description |
|--------|------|-------------|
| id | INT | Primary Key |
| cache_type | VARCHAR(10) | LRU or LFU |
| hits | INT | Cache hits |
| misses | INT | Cache misses |
| evictions | INT | Total evictions |
| recorded_at | TIMESTAMP | Recording timestamp |

## Troubleshooting

### Connection Refused
- Ensure MySQL Server is running
- Check if port 3306 is open
- Verify MySQL credentials

### Driver Not Found
- Ensure MySQL JDBC driver jar is in the classpath
- Driver location: `lib/mysql-connector-j-9.5.0/`

### Permission Denied
- Verify the MySQL user has proper privileges
- Try using 'root' user with correct password

## Features
- Automatic database initialization
- Persistent cache entry storage
- Performance metrics tracking
- Event logging for evictions
- Support for both LRU and LFU cache policies
