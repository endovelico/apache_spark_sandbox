package com.apache.spark.config;

import org.apache.spark.sql.SparkSession;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SparkConfig {

    @Bean
    public SparkSession sparkSession() {

        return SparkSession.builder()
                .appName("Spring Spark Demo")
                .master("local[*]")       // Run locally using all CPU cores
                .config("spark.driver.host", "localhost")
                .getOrCreate();
    }
}