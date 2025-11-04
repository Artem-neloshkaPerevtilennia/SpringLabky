package org.springlabs.libraryservice.services;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springlabs.libraryservice.dto.BookDto;
import org.springlabs.libraryservice.dto.BookFilterDto;
import org.springlabs.libraryservice.models.Book;
import org.springlabs.libraryservice.repositories.BookRepository;
import org.springlabs.libraryservice.repositories.AuthorRepository;
import org.springlabs.libraryservice.repositories.KeyWordRepository;
import org.springlabs.libraryservice.repositories.UserRepository;
import org.springlabs.libraryservice.repositories.specification.BookSpecification;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final KeyWordRepository keyWordRepository;
    private final UserRepository userRepository;


    public BookDto findById(UUID bookId) {
        var book = bookRepository.findById(bookId);
        return book.map(BookDto::convert).orElseGet(BookDto::new);
    }

    public BookDto create(BookDto bookDto) {
        Book book = BookDto.convert(bookDto);
        book.setAuthors(authorRepository.findAllById(bookDto.getAuthors().stream().map(a -> a.getId()).collect(Collectors.toList())));
        book.setKeyWords(keyWordRepository.findAllById(bookDto.getKeywords().stream().map(k -> k.getId()).collect(Collectors.toList())));
        bookRepository.save(book);
        return bookDto;
    }

    public List<BookDto> findAll(){
        var books = bookRepository.findAll();
        return books.stream().map(BookDto::convert).toList();
    }

    public List<BookDto> findAllByAuthor(UUID authorId) {
        var books = bookRepository.findByAuthor(authorId);
        return books.stream().map(BookDto::convert).toList();
    }

    public List<BookDto> findAllByTitle(String title) {
        var books = bookRepository.findByTitle(title);
        return books.stream().map(BookDto::convert).toList();
    }

    public List<BookDto> findAllByPublishingDate(LocalDate publishingDate) {
        var books = bookRepository.findAllByPublishingDate(publishingDate);
        return books.stream().map(BookDto::convert).toList();
    }

    public void delete(UUID bookId) {
        bookRepository.deleteById(bookId);
    }

    public BookDto update(UUID bookId, BookDto bookDto) {
        Book existingBook = bookRepository.findById(bookId).orElseThrow(() -> new IllegalArgumentException("Book not found"));
        existingBook.setTitle(bookDto.getTitle());
        existingBook.setPublishedDate(bookDto.getPublishedDate());
        existingBook.setAuthors(authorRepository.findAllById(bookDto.getAuthors().stream().map(a -> a.getId()).collect(Collectors.toList())));
        existingBook.setKeyWords(keyWordRepository.findAllById(bookDto.getKeywords().stream().map(k -> k.getId()).collect(Collectors.toList())));
        bookRepository.save(existingBook);
        return BookDto.convert(existingBook);
    }
    public List<BookDto> findByAuthorFirstName(String firstName) {
        return bookRepository.findByAuthorFirstName(firstName).stream().map(BookDto::convert).toList();
    }

    public List<BookDto> findByAuthorSurname(String surname) {
        return bookRepository.findByAuthorSurname(surname).stream().map(BookDto::convert).toList();
    }

    public List<BookDto> findByKeyword(String keyword) {
        return bookRepository.findAllByKeyWord(keyword).stream().map(BookDto::convert).toList();
    }

    public Page<BookDto> findWithFilters(BookFilterDto filter, Pageable pageable) {
        Specification<Book> spec = (root, query, criteriaBuilder) -> criteriaBuilder.conjunction();

        if (StringUtils.hasText(filter.getTitle())) {
            spec = spec.and(BookSpecification.hasTitle(filter.getTitle()));
        }
        if (filter.getAuthorId() != null) {
            spec = spec.and(BookSpecification.hasAuthor(filter.getAuthorId()));
        }
        if (StringUtils.hasText(filter.getKeyword())) {
            spec = spec.and(BookSpecification.hasKeyword(filter.getKeyword()));
        }
        if (filter.getPublishedDate() != null) {
            spec = spec.and(BookSpecification.publishedOnDate(filter.getPublishedDate()));
        }

        Page<Book> bookPage = bookRepository.findAll(spec, pageable);
        return bookPage.map(BookDto::convert);
    }
}