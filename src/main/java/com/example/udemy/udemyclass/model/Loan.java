package com.example.udemy.udemyclass.model;

import java.time.LocalDate;

import com.example.udemy.udemyclass.enums.LoanStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "loans")
@Data
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relación con usuario
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Relación con libro
    @ManyToOne
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    private LocalDate loanDate;   // fecha de préstamo
    private LocalDate dueDate;    // fecha de devolución programada
    private LocalDate returnDate; // fecha real de devolución

    @Enumerated(EnumType.STRING)
    private LoanStatus status; // ACTIVE, RETURNED, LATE

    // getters y setters
}

