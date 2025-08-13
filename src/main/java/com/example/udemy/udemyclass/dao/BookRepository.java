package com.example.udemy.udemyclass.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.udemy.udemyclass.model.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByAuthor(String author);
    List<Book> findByCategory(String category);
    List<Book> findByPriceBetween(Double minPrice, Double maxPrice);
    List<Book> findByTitleContaining(String title);
    List<Book> findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(String keyword, String keyword2);
    
    // Additional query methods can be defined here if needed

}
