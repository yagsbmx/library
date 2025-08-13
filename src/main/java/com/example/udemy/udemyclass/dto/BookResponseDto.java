package com.example.udemy.udemyclass.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BookResponseDto {
    private String id;
    private String title;
    private String author;
    private String isbn;
    private String publisher;
    private int publicationYear;
    private double price;
    private Integer stock;
    private String category;
    private String description;


}
