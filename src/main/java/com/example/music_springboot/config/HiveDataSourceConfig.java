package com.example.music_springboot.config;

import org.apache.commons.dbcp.BasicDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import javax.sql.DataSource;

@Configuration
public class HiveDataSourceConfig {
    @Bean
    public DataSource hiveDataSource() {
        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setDriverClassName("org.apache.hive.jdbc.HiveDriver");
        dataSource.setUrl("jdbc:hive2://192.168.100.220:10000/default");
        dataSource.setUsername("hive");
        dataSource.setPassword("");
        return dataSource;
    }
}