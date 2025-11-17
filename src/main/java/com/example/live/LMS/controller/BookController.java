package com.example.live.LMS.controller;

import com.example.live.LMS.entity.Book;
import com.example.live.LMS.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookRepository bookRepository;

    @GetMapping
    public List<Book> getAllBooks(){ return bookRepository.findAll(); }

    @GetMapping("/{isbn}")
    public Book getBookByIsbn(@PathVariable String isbn){ return bookRepository.findById(isbn).get();}

    @PostMapping
    public Book createBook(@PathVariable Book book){ return bookRepository.save(book);}

    @DeleteMapping("/{isbn}")
    public String deleteBook(@PathVariable String isbn){
        try {
            bookRepository.findById(isbn).get();
            bookRepository.deleteById(isbn);
            return "Book Deleted SuccessFully";
        }catch(Exception e){
            return "Book not found";
        }
    }

    @PutMapping("/{isbn}")
    public Book updateBook(@PathVariable String isbn, @RequestBody Book book){
        Book existing  = bookRepository.findById(isbn).get();
        existing.setBookName(book.getBookName());
        return bookRepository.save(existing);
    }
}
