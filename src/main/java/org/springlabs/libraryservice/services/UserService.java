package org.springlabs.libraryservice.services;

import org.springlabs.libraryservice.dto.BookDto;
import org.springlabs.libraryservice.dto.RegistrationRequest;
import org.springlabs.libraryservice.dto.UserDto;
import org.springlabs.libraryservice.models.Book;
import org.springlabs.libraryservice.models.Role;
import org.springlabs.libraryservice.models.User;
import org.springlabs.libraryservice.repositories.BookRepository;
import org.springlabs.libraryservice.repositories.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, BookRepository bookRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));
    }

    public UserDto registerUser(RegistrationRequest request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username is already taken");
        }
        User newUser = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.ROLE_USER)
                .build();
        newUser.setFavoriteBooks(new HashSet<>());
        return UserDto.convert(userRepository.save(newUser));
    }

    @Transactional
    public UserDto addBookToFavorites(String username, UUID bookId) {
        User user = (User) loadUserByUsername(username);
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found"));
        user.getFavoriteBooks().add(book);
        return UserDto.convert(userRepository.save(user));
    }

    @Transactional
    public UserDto removeBookFromFavorites(String username, UUID bookId) {
        User user = (User) loadUserByUsername(username);
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found"));
        user.getFavoriteBooks().remove(book);
        return UserDto.convert(userRepository.save(user));
    }

    public Set<BookDto> getFavoriteBooks(String username) {
        User user = (User) loadUserByUsername(username);
        return user.getFavoriteBooks().stream()
                .map(BookDto::convert)
                .collect(Collectors.toSet());
    }
}