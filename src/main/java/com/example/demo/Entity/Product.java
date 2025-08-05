// src/main/java/com/example/demo/entity/Product.java
package com.example.demo.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.nio.file.FileStore;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private double price;

    @Column
    private String description;

}