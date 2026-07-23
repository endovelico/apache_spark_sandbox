package com.apache.spark.runner;

import com.apache.spark.service.SparkTestService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class SparkRunner implements CommandLineRunner {

    private final SparkTestService service;

    public SparkRunner(SparkTestService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) {

        service.runDemo();
    }
}
