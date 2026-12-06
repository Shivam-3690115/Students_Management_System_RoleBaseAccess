package com.Students.config;

import java.sql.Connection;
import java.sql.SQLException;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class Config {

    private static final HikariDataSource dataSource ;
    static{
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mysql://localhost:3306/Student_MS");
        config.setUsername("root");
        config.setPassword("Greeky#369");
        config.setMaximumPoolSize(10);
        config.setMinimumIdle(2);
        config.setConnectionTimeout(3_00_000);
        config.setIdleTimeout(6_00_000);
        config.setMaxLifetime(18_00_000);

        config.setPoolName("StudentManagementSystemPool");

        dataSource = new HikariDataSource(config);
    } 

    public static Connection getConnection() throws SQLException{
        return dataSource.getConnection();
    }

    public static void stutdown(){
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
        }
    }
}

