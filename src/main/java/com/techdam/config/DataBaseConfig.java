package com.techdam.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

public class DataBaseConfig {
    private static HikariDataSource dataSource;

    static {
        try (InputStream input = DataBaseConfig.class.getClassLoader().getResourceAsStream("database.properties")) {
            Properties props = new Properties();
            props.load(input);

            HikariConfig config = new HikariConfig();
            config.setJdbcUrl(props.getProperty("jdbc.url"));
            config.setUsername(props.getProperty("jdbc.username"));
            config.setPassword(props.getProperty("jdbc.password"));
            config.setMaximumPoolSize(Integer.parseInt(props.getProperty("jdbc.pool.size")));
            dataSource = new HikariDataSource(config);
        } catch (Exception e) {
            throw new RuntimeException("Error cargando configuración de la BD", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

    public static void close() {
        if (dataSource != null) dataSource.close();
    }
}

