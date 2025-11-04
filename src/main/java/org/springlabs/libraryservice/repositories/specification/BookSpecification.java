package org.springlabs.libraryservice.repositories.specification;

import jakarta.persistence.criteria.Join;
import org.springlabs.libraryservice.models.Author;
import org.springlabs.libraryservice.models.Book;
import org.springlabs.libraryservice.models.KeyWord;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.UUID;

public final class BookSpecification {

    private BookSpecification() {}

    public static Specification<Book> hasTitle(String title) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.like(criteriaBuilder.lower(root.get("title")), "%" + title.toLowerCase() + "%");
    }


    public static Specification<Book> hasAuthor(UUID authorId) {
        return (root, query, criteriaBuilder) -> {
            // Щоб уникнути дублікатів при join, можна додати distinct
            query.distinct(true);
            Join<Book, Author> authorJoin = root.join("authors");
            return criteriaBuilder.equal(authorJoin.get("id"), authorId);
        };
    }


    public static Specification<Book> hasKeyword(String keyword) {
        return (root, query, criteriaBuilder) -> {
            query.distinct(true);
            Join<Book, KeyWord> keywordJoin = root.join("keyWords");
            return criteriaBuilder.equal(keywordJoin.get("word"), keyword);
        };
    }

    public static Specification<Book> publishedOnDate(LocalDate publishedDate) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("publishedDate"), publishedDate);
    }
}
