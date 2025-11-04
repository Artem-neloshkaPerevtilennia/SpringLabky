package org.springlabs.libraryservice.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "KEY_WORDS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class KeyWord {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String word;

    @ManyToMany(mappedBy = "keyWords")
    private List<Book> books = new ArrayList<>();
}
