package com.example.multi_datasource.datasource;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.stereotype.Component;

import java.sql.SQLException;

@Component
public class HikariLoader {

    private final HikariDataSource hikariDataSource;

    @Autowired
    public HikariLoader(HikariDataSource hikariDataSource) {
        this.hikariDataSource = hikariDataSource;
    }

    @Autowired
    public void run(ApplicationArguments arguments) throws SQLException {
        hikariDataSource.getConnection();
    }
}
