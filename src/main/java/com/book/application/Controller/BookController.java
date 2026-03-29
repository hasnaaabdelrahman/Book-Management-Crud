package com.book.application.Controller;

import com.book.application.Entities.Book;
import com.book.application.Services.BookServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/book/v1")
public class BookController {

    private final BookServices bookServices;

    @Autowired
    public BookController(BookServices bookServices) {
        this.bookServices = bookServices;
    }

    @PostMapping("/addBook")
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
      final Book savedBook =  bookServices.addBook(book);
      return ResponseEntity.ok(savedBook);

    }
    @GetMapping("/getBook/{bookName}")
    public ResponseEntity<Book> getBook(@PathVariable("bookName") String name) {
        final Book book = bookServices.getBook(name);
        return ResponseEntity.ok(book);
    }
    @PutMapping ("/updateBook")
    public ResponseEntity<Book> updateBook(@RequestBody Book book) {
        final Book updateddBook =  bookServices.updateBook(book);
        return ResponseEntity.ok(updateddBook);
    }
    @DeleteMapping("/deleteBook/{id}")
    public ResponseEntity<Book> deleteBook(@PathVariable("id") Integer id) {
            bookServices.deletBook(id);
            return ResponseEntity.ok().build();
    }

}
