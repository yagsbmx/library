package com.example.udemy.udemyclass.controller;

import com.example.udemy.udemyclass.model.Loan;
import com.example.udemy.udemyclass.service.LoanService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerLoan(@RequestParam Long userId, @RequestParam Long bookId) {
        try {
            Loan loan = loanService.registerLoan(userId, bookId);
            return ResponseEntity.ok(loan);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/return/{loanId}")
    public ResponseEntity<?> returnBook(@PathVariable Long loanId) {
        try {
            Loan loan = loanService.returnBook(loanId);
            return ResponseEntity.ok(loan);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/history/{userId}")
    public ResponseEntity<List<Loan>> getLoanHistoryByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(loanService.getLoanHistoryByUser(userId));
    }
}
