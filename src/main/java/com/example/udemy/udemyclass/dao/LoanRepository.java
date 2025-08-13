package com.example.udemy.udemyclass.dao;

import com.example.udemy.udemyclass.enums.LoanStatus;
import com.example.udemy.udemyclass.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface LoanRepository extends JpaRepository<Loan, Long> {
    Optional<Loan> findByBookIdAndStatus(Long bookId, LoanStatus status);
    List<Loan> findByUserId(Long userId);
}
