package com.example.udemy.udemyclass.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.udemy.udemyclass.dto.BookProductRequest;
import com.example.udemy.udemyclass.dto.BookProductResponse;
import com.example.udemy.udemyclass.dto.ErrorResponse;
import com.example.udemy.udemyclass.model.Book;
import com.example.udemy.udemyclass.service.BookService;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping("/library")
    public ResponseEntity<?> create(@RequestBody BookProductRequest bookProductRequest) {
        try {
            if (bookProductRequest.getTitle() == null || bookProductRequest.getTitle().isEmpty()) {
                return ResponseEntity.badRequest().body(new ErrorResponse("Validation Error", "Title is required"));
            }
            if (bookProductRequest.getAuthor() == null || bookProductRequest.getAuthor().isEmpty()) {
                return ResponseEntity.badRequest().body(new ErrorResponse("Validation Error", "Author is required"));
            }

            BookProductResponse bookProductResponse = this.bookService.create(bookProductRequest);
            return ResponseEntity.ok(bookProductResponse);

        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse("Error en la creación del libro", e.getMessage()));
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateBook(@PathVariable Long id, @RequestBody BookProductRequest bookProductRequest) {
        try {
            Book bookToUpdate = convertToBook(bookProductRequest);
            Book updatedBook = bookService.updateBook(id, bookToUpdate);
            BookProductResponse response = convertToBookProductResponse(updatedBook);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse("Error updating book", e.getMessage()));
        }
    }

    // Convertir DTO request a entidad Book
    private Book convertToBook(BookProductRequest request) {
        Book book = new Book();
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setIsbn(request.getIsbn());
        book.setPublisher(request.getPublisher());
        book.setPublicationYear(request.getPublicationYear());
        book.setPrice(request.getPrice());
        book.setDescription(request.getDescription());
        book.setStock(request.getStock());
        book.setCategory(request.getCategory());
        return book;
    }

    // Convertir entidad Book a DTO response
    private BookProductResponse convertToBookProductResponse(Book book) {
        return new BookProductResponse(
            book.getId(),
            book.getTitle(),
            book.getAuthor(),
            book.getIsbn(),
            book.getPublisher(),
            book.getPublicationYear(),
            book.getPrice(),
            book.getStock(),
            book.getCategory(),
            book.getDescription(),
            null  // Puedes enviar un mensaje personalizado si quieres
        );
    }
    @DeleteMapping("/delete/{id}")

    public ResponseEntity<String> delete(@PathVariable Long id) {
        try {
            bookService.deleteBook(id);
            return ResponseEntity.ok("Libro eliminado con éxito");
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body("Error al eliminar el libro: " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBookById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(bookService.getBookById(id));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse("Error fetching book", e.getMessage()));
        }
    }
@GetMapping("/all")
public ResponseEntity<?> getAllBooks() {
    try {
        List<Book> books = (List<Book>) bookService.getAllBooks();
        List<BookProductResponse> responseList = books.stream()
                .map(book -> new BookProductResponse(
                        book.getId(),
                        book.getTitle(),
                        book.getAuthor(),
                        book.getIsbn(),
                        book.getPublisher(),
                        book.getPublicationYear(),
                        book.getPrice(),
                        book.getStock(),
                        book.getCategory(),
                        book.getDescription(),
                        null
                ))
                .toList();

        return ResponseEntity.ok(responseList);
    } catch (Exception e) {
        return ResponseEntity.badRequest()
                .body(new ErrorResponse("Error fetching books", e.getMessage()));
    }
}



}
