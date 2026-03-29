package com.book.application.Services;

import com.book.application.Entities.Book;
import com.book.application.Repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookServices {
    @Autowired
    BookRepository bookRepository;
    public Book addBook(Book book) {
          Book save =  bookRepository.save(book);
          return save;
    }
    public Book getBook(String name) {
      Book book =  bookRepository.findBookByTitle(name);
      return book;
    }
    public Book updateBook(Book book) {
        Book newBook = bookRepository.save(book);
        return newBook;
    }
    public void deletBook(Integer id) {
         bookRepository.deleteById(id);
    }
}
