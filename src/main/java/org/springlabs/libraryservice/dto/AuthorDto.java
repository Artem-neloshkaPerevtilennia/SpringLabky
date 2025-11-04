package org.springlabs.libraryservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springlabs.libraryservice.models.Author;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthorDto {
    private UUID id;
    private String firstName;
    private String surname;

    public static AuthorDto convert(Author author) {
        AuthorDto dto = new AuthorDto();
        dto.setId(author.getId());
        dto.setFirstName(author.getFirstName());
        dto.setSurname(author.getSurname());
        return dto;
    }

    public static Author convertToAuthor(AuthorDto dto) {
        Author author = new Author();
        author.setFirstName(dto.getFirstName());
        author.setSurname(dto.getSurname());
        return author;
    }
}
