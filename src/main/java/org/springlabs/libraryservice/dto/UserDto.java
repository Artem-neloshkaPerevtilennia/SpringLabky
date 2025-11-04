package org.springlabs.libraryservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springlabs.libraryservice.models.User;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    private UUID id;
    private String username;
    private String email;
    private Set<BookDto> favoriteBooks;

    public static UserDto convert(User user) {
        return new UserDto(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getFavoriteBooks().stream().map(BookDto::convert).collect(Collectors.toSet())
        );
    }
}