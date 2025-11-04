package org.springlabs.libraryservice.rest;

import org.springlabs.libraryservice.dto.BookDto;
import org.springlabs.libraryservice.dto.UserDto;
import org.springlabs.libraryservice.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Set;
import java.util.UUID;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/favorites/{bookId}")
    public ResponseEntity<UserDto> addBookToFavorites(@PathVariable UUID bookId, Principal principal) {
        UserDto updatedUser = userService.addBookToFavorites(principal.getName(), bookId);
        return ResponseEntity.ok(updatedUser);
    }

    @DeleteMapping("/favorites/{bookId}")
    public ResponseEntity<UserDto> removeBookFromFavorites(@PathVariable UUID bookId, Principal principal) {
        UserDto updatedUser = userService.removeBookFromFavorites(principal.getName(), bookId);
        return ResponseEntity.ok(updatedUser);
    }

    @GetMapping("/favorites")
    public ResponseEntity<Set<BookDto>> getFavoriteBooks(Principal principal) {
        Set<BookDto> favorites = userService.getFavoriteBooks(principal.getName());
        return ResponseEntity.ok(favorites);
    }
}