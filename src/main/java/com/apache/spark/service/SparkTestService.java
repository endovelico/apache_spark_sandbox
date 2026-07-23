package com.apache.spark.service;

import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

import static org.apache.spark.sql.functions.*;

@Service
public class SparkTestService {

    private final SparkSession spark;

    public SparkTestService(SparkSession spark) {
        this.spark = spark;
    }

    public void runDemo() {

        List<String> words = Arrays.asList(
                "apple",
                "banana",
                "apple",
                "orange",
                "banana",
                "apple"
        );

        Dataset<String> ds = spark.createDataset(
                words,
                org.apache.spark.sql.Encoders.STRING());

        Dataset<Row> df = ds.toDF("word");

        System.out.println("Original Data");

        df.show();

        Dataset<Row> counts = df.groupBy("word")
                .count()
                .orderBy(desc("count"));

        System.out.println("Word Counts");

        counts.show();

        long total = df.count();

        System.out.println("Total words = " + total);
    }
}