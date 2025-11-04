package org.springlabs.libraryservice.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Builder
@Table(name = "BOOKS")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String title;
    private LocalDate publishedDate;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "book_authors", joinColumns = @JoinColumn(name = "book_id"), inverseJoinColumns = @JoinColumn(name="author_id"))
    private List<Author> authors = new ArrayList<>();

    @ManyToMany(fetch = FetchType.LAZY)
            @JoinTable(name = "book_keywords", joinColumns = @JoinColumn(name="book_id"), inverseJoinColumns = @JoinColumn(name="keyword_id"))
    private List<KeyWord> keyWords = new ArrayList<>();

    @ManyToMany(mappedBy = "favoriteBooks", fetch = FetchType.LAZY)
    private Set<User> favoritedByUsers = new HashSet<>();
}
