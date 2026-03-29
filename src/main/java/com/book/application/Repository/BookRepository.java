package com.book.application.Repository;

import com.book.application.Entities.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book , Integer> {
    public Book findBookByTitle(String title);
}
