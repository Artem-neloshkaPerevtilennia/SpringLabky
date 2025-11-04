package org.springlabs.libraryservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springlabs.libraryservice.models.KeyWord;

import java.util.List;
import java.util.UUID;

@Repository
public interface KeyWordRepository extends JpaRepository<KeyWord, UUID> {

    @Query("SELECT k FROM KeyWord k JOIN k.books b WHERE b.id = :bookId")
    List<KeyWord> findAllByBook(@Param("bookId") UUID bookId);
}
