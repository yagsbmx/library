package com.example.udemy.udemyclass.dto;

import lombok.Data;

@Data
public class BookUserRequest {
    private String id;
    private String username;
    private String email;
    private String phone;
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private String country;


}
