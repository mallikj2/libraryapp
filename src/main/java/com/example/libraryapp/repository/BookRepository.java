package com.example.libraryapp.repository;

import com.example.libraryapp.domain.Book;
import com.example.libraryapp.domain.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByCategory(Category category);

    @Query("SELECT b FROM Book b")
    Page<Book> findAllPaginated(Pageable pageable);
}
