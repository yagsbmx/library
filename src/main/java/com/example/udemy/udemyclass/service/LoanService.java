package com.example.udemy.udemyclass.service;

import com.example.udemy.udemyclass.dao.BookRepository;
import com.example.udemy.udemyclass.dao.LoanRepository;
import com.example.udemy.udemyclass.dao.UserRepository;
import com.example.udemy.udemyclass.model.Book;
import com.example.udemy.udemyclass.model.Loan;
import com.example.udemy.udemyclass.model.User;
import com.example.udemy.udemyclass.enums.LoanStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
public class LoanService {

    private final LoanRepository loanRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;

    public LoanService(LoanRepository loanRepository, UserRepository userRepository, BookRepository bookRepository) {
        this.loanRepository = loanRepository;
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
    }

    @Transactional
    public Loan registerLoan(Long userId, Long bookId) {
        // Validar que el usuario exista
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // Validar que el libro exista
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));

        // Validar que el libro no esté prestado actualmente
        loanRepository.findByBookIdAndStatus(bookId, LoanStatus.ACTIVE)
                .ifPresent(l -> { throw new RuntimeException("El libro ya está prestado"); });

        Loan loan = new Loan();
        loan.setUser(user);
        loan.setBook(book);
        loan.setLoanDate(LocalDate.now());
        loan.setDueDate(LocalDate.now().plusDays(14)); // plazo de 14 días
        loan.setStatus(LoanStatus.ACTIVE);

        return loanRepository.save(loan);
    }

    @Transactional
    public Loan returnBook(Long loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado"));

        loan.setReturnDate(LocalDate.now());
        loan.setStatus(LoanStatus.RETURNED);

        return loanRepository.save(loan);
    }

    public List<Loan> getLoanHistoryByUser(Long userId) {
        return loanRepository.findByUserId(userId);
    }
}
