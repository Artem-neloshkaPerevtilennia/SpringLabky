package org.springlabs.libraryservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springlabs.libraryservice.models.Author;

import java.util.List;
import java.util.UUID;

@Repository
public interface AuthorRepository extends JpaRepository<Author, UUID> {

    @Query("SELECT a FROM Book b JOIN b.authors a WHERE b.id = :bookId")
    List<Author> findAllByBook(@Param("bookId") UUID bookId);

    @Query("SELECT a FROM Author a WHERE a.firstName = :firstName")
    List<Author> findAllByFirstName(@Param("firstName") String firstName);

    @Query("SELECT a FROM Author a WHERE a.surname = :surname")
    List<Author> findAllBySurname(@Param("surname") String surname);

}
