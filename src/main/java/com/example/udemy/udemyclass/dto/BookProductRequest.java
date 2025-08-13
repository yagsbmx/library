package com.example.udemy.udemyclass.dto;

import lombok.Data;

@Data
public class BookProductRequest {
    private String title;
    private String author;
    private String isbn;
    private String publisher;
    private int publicationYear;
    private double price;
    private String description;
    private Integer stock;     // ✅ Campo agregado para que Lombok genere getStock()
    private String category;   // ✅ Campo agregado para que Lombok genere getCategory()
}
