package com.example.multidb.config;

import org.apache.ibatis.mapping.DatabaseIdProvider;
import org.apache.ibatis.mapping.VendorDatabaseIdProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Properties;

@Configuration
public class MyBatisConfig {

    @Bean
    public DatabaseIdProvider databaseIdProvider() {
        VendorDatabaseIdProvider provider = new VendorDatabaseIdProvider();
        Properties properties = new Properties();
        // key 是 jdbc 元数据返回的 DatabaseProductName 前缀（vendor 名）
        // value 是你自定义的 databaseId 标签
        properties.setProperty("MySQL", "mysql");
        properties.setProperty("PostgreSQL", "pg");
        // properties.setProperty("DM DBMS", "dm");  // 达梦
        provider.setProperties(properties);
        return provider;
    }
}