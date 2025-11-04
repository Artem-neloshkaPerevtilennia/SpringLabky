package org.springlabs.libraryservice.config;

import org.springframework.transaction.annotation.Transactional;
import org.springlabs.libraryservice.models.Author;
import org.springlabs.libraryservice.models.Book;
import org.springlabs.libraryservice.models.KeyWord;
import org.springlabs.libraryservice.repositories.AuthorRepository;
import org.springlabs.libraryservice.repositories.BookRepository;
import org.springlabs.libraryservice.repositories.KeyWordRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

@Configuration
public class DataInitializer {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;
    private final KeyWordRepository keyWordRepository;

    public DataInitializer(AuthorRepository authorRepository, BookRepository bookRepository,
                           KeyWordRepository keyWordRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
        this.keyWordRepository = keyWordRepository;
    }

    @Bean
    @Transactional
    public CommandLineRunner initData() {
        return args -> {

            Author tolkien = Author.builder()
                    .firstName("J.R.R.")
                    .surname("Tolkien")
                    .books(new ArrayList<>())
                    .build();
            Author orwell = Author.builder()
                    .firstName("George")
                    .surname("Orwell")
                    .books(new ArrayList<>())
                    .build();
            authorRepository.saveAll(List.of(tolkien, orwell));

            Book hobbit = Book.builder()
                    .title("The Hobbit")
                    .publishedDate(LocalDate.of(1937, 9, 21))
                    .authors(new ArrayList<>())
                    .keyWords(new ArrayList<>())
                    .build();
            Book lotr = Book.builder()
                    .title("The Lord of the Rings")
                    .publishedDate(LocalDate.of(1954, 7, 29))
                    .authors(new ArrayList<>())
                    .keyWords(new ArrayList<>())
                    .build();

            hobbit.getAuthors().add(tolkien);
            lotr.getAuthors().add(tolkien);

            bookRepository.saveAll(List.of(hobbit, lotr));

            tolkien.getBooks().add(hobbit);
            tolkien.getBooks().add(lotr);

            bookRepository.saveAll(List.of(hobbit, lotr));
        };
    }

}

