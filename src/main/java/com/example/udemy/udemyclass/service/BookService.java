package com.example.udemy.udemyclass.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import com.example.udemy.udemyclass.dao.BookRepository;
import com.example.udemy.udemyclass.dto.BookProductRequest;
import com.example.udemy.udemyclass.dto.BookProductResponse;
import com.example.udemy.udemyclass.model.Book;

@Service
public class BookService {

    private final BookRepository bookRepository;

    // Inyección por constructor
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Crear libro desde un DTO
    public BookProductResponse create(BookProductRequest bookProductRequest) {
        Book book = new Book();
        book.setTitle(bookProductRequest.getTitle());
        book.setAuthor(bookProductRequest.getAuthor());
        book.setIsbn(bookProductRequest.getIsbn());
        book.setDescription(bookProductRequest.getDescription());
        book.setPrice(bookProductRequest.getPrice());
        book.setStock(bookProductRequest.getStock());
        book.setCategory(bookProductRequest.getCategory());
        book.setPublicationYear(bookProductRequest.getPublicationYear());
        book.setPublisher(bookProductRequest.getPublisher());

        validateBookFields(book);

        Book savedBook = bookRepository.save(book);

        return new BookProductResponse(
            savedBook.getId(),
            savedBook.getTitle(),
            savedBook.getAuthor(),
            savedBook.getIsbn(),
            savedBook.getPublisher(),
            savedBook.getPublicationYear(),
            savedBook.getPrice(),
            savedBook.getStock(),
            savedBook.getCategory(),
            savedBook.getDescription(),
            null // mensaje opcional
        );
    }

    // Otros métodos sin cambios...

    public Book updateBook(Long id, Book bookDetails) {
        Book book = bookRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found with id: " + id));

        if (bookDetails.getTitle() != null && !bookDetails.getTitle().isEmpty()) {
            book.setTitle(bookDetails.getTitle());
        }
        if (bookDetails.getAuthor() != null && !bookDetails.getAuthor().isEmpty()) {
            book.setAuthor(bookDetails.getAuthor());
        }
        if (bookDetails.getIsbn() != null && !bookDetails.getIsbn().isEmpty()) {
            book.setIsbn(bookDetails.getIsbn());
        }
        if (bookDetails.getDescription() != null) {
            book.setDescription(bookDetails.getDescription());
        }
        if (bookDetails.getPrice() != null) {
            book.setPrice(bookDetails.getPrice());
        }
        if (bookDetails.getStock() != null) {
            book.setStock(bookDetails.getStock());
        }
        if (bookDetails.getCategory() != null && !bookDetails.getCategory().isEmpty()) {
            book.setCategory(bookDetails.getCategory());
        }
        if (bookDetails.getPublisher() != null) {
            book.setPublisher(bookDetails.getPublisher());
        }
        if (bookDetails.getPublicationYear() != null) {
            book.setPublicationYear(bookDetails.getPublicationYear());
        }

        return bookRepository.save(book);
    }

    private void validateBookFields(Book book) {
        if (book.getTitle() == null || book.getTitle().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Book title cannot be null or empty");
        }
        if (book.getAuthor() == null || book.getAuthor().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Book author cannot be null or empty");
        }
        if (book.getIsbn() == null || book.getIsbn().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Book ISBN cannot be null or empty");
        }
        if (book.getPrice() == null || book.getPrice() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Book price must be greater than zero");
        }
        if (book.getStock() == null || book.getStock() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Book stock cannot be negative"); 
        }
        if (book.getCategory() == null || book.getCategory().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Book category cannot be null or empty");
        }
        if (book.getDescription() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Book description cannot be null");
        }
        if (book.getDescription().length() > 500) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Book description cannot exceed 500 characters");
        }
    }

    public void deleteBook(Long id) {
    if (!bookRepository.existsById(id)) {
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found with id: " + id);
    }
    bookRepository.deleteById(id);
}

    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found with id: " + id));
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
}

}
