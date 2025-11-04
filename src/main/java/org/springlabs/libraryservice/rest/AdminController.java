package org.springlabs.libraryservice.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springlabs.libraryservice.dto.BookDto;
import org.springlabs.libraryservice.services.BookService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final BookService bookService;

    @Autowired
    public AdminController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping("/books")
    public BookDto createBook(@RequestBody BookDto bookDto) {
        return bookService.create(bookDto);
    }

    @PutMapping("/books/{id}")
    public BookDto updateBook(@PathVariable UUID id, @RequestBody BookDto bookDto) {
        return bookService.update(id, bookDto);
    }

    @DeleteMapping("/books/{id}")
    public void deleteBook(@PathVariable UUID id) {
        bookService.delete(id);
    }

    @GetMapping("/books")
    public List<BookDto> getAllBooks() {
        return bookService.findAll();
    }
}