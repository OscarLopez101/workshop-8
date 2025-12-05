package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import javax.sql.DataSource;

public class DataSourceFactory {

    private static DataSource dataSource;

    public static DataSource get() {
        if (dataSource == null) {
            dataSource = create();
        }
        return dataSource;
    }

    private static DataSource create() {
        Properties props = new Properties();
        try (InputStream in = DataSourceFactory.class
                .getClassLoader()
                .getResourceAsStream("application.properties")) {
            if (in != null) props.load(in);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load application.properties", e);
        }

        String url = props.getProperty("db.url", System.getenv("DB_URL"));
        String user = props.getProperty("db.user", System.getenv("DB_USER"));
        String pass = props.getProperty("db.password", System.getenv("DB_PASSWORD"));
        int initSize = Integer.parseInt(props.getProperty("db.pool.initialSize", "2"));
        int maxTotal = Integer.parseInt(props.getProperty("db.pool.maxTotal", "10"));

        BasicDataSource bds = new BasicDataSource();
        bds.setUrl(url);
        bds.setUsername(user);
        bds.setPassword(pass);
        bds.setInitialSize(initSize);
        bds.setMaxTotal(maxTotal);

        // Optional: reasonable defaults
        bds.setDefaultAutoCommit(true);
        bds.setMaxIdle(8);
        bds.setMinIdle(1);

        return bds;
    }
}