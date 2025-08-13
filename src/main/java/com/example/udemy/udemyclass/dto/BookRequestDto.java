package com.example.udemy.udemyclass.dto;

import lombok.Data;

@Data
public class BookRequestDto {
    private String id;
    private String username;
    private String email;
    private String phone;
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private String country;
    private String title;
    private String author;
    private String isbn;
    private String publisher;
    private int publicationYear;
    private double price;
    private int stock; // ✅ agregado para evitar error en BookService
    private String category;
    private String description;
}

