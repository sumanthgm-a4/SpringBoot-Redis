package com.example.redis_gradle_project.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import lombok.Data;

@Data
@RedisHash("product")
public class Product {

    @Id
    private Long id;
    private String name;
    private double price;
}
