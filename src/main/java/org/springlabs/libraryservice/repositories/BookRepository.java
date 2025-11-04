package org.springlabs.libraryservice.repositories;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springlabs.libraryservice.models.Book;

import java.awt.print.Pageable;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface BookRepository extends JpaRepository<Book, UUID>, JpaSpecificationExecutor<Book> {

    @Query("SELECT b FROM Book b JOIN b.authors a WHERE a.id = :authorId")
    List<Book> findByAuthor(@Param("authorId") UUID authorId);

    @Query("SELECT b FROM Book b WHERE b.title = :title")
    List<Book> findByTitle(@Param("title") String title);

    @Query("SELECT b FROM Book b WHERE b.publishedDate = :publishingDate")
    List<Book> findAllByPublishingDate(@Param("publishingDate") LocalDate publishingDate);

    @Query("SELECT b FROM Book b JOIN b.keyWords k WHERE k.word = :keyword")
    List<Book> findAllByKeyWord(@Param("keyword") String keyword);

    @Query("SELECT b FROM Book b JOIN b.authors a WHERE a.firstName = :firstName")
    List<Book> findByAuthorFirstName(@Param("firstName") String firstName);

    @Query("SELECT b FROM Book b JOIN b.authors a WHERE a.surname = :surname")
    List<Book> findByAuthorSurname(@Param("surname") String surname);

}
