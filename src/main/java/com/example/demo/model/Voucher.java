package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity // This tells JPA to create a table in the database called 'Voucher'
@Data   // This is Lombok! It automatically creates getters, setters, and toString()
public class Voucher {

    @Id // This tells the database this is the Primary Key (unique ID)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Automatically counts 1, 2, 3...
    private Long id;

    private String code;       // e.g., "SAVE10"
    private int discountAmount; // e.g., 10
    private String storeName;   // e.g., "Zudio"
}