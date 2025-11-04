package org.springlabs.libraryservice.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springlabs.libraryservice.dto.BookDto;
import org.springlabs.libraryservice.services.BookService;

import java.util.List;

@RestController
@RequestMapping("/api/guest")
public class GuestController {

    private final BookService bookService;

    @Autowired
    public GuestController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/books/by-author-firstname")
    public List<BookDto> findByAuthorFirstName(@RequestParam String firstName) {
        return bookService.findByAuthorFirstName(firstName);
    }

    @GetMapping("/books/by-author-surname")
    public List<BookDto> findByAuthorSurname(@RequestParam String surname) {
        return bookService.findByAuthorSurname(surname);
    }

    @GetMapping("/books/by-title")
    public List<BookDto> findByTitle(@RequestParam String title) {
        return bookService.findAllByTitle(title);
    }

    @GetMapping("/books/by-keyword")
    public List<BookDto> findByKeyword(@RequestParam String keyword) {
        return bookService.findByKeyword(keyword);
    }
}