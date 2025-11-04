package org.springlabs.libraryservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springlabs.libraryservice.dto.BookDto;
import org.springlabs.libraryservice.dto.BookFilterDto;
import org.springlabs.libraryservice.dto.UserDto;
import org.springlabs.libraryservice.models.User;
import org.springlabs.libraryservice.services.AuthorService;
import org.springlabs.libraryservice.services.BookService;
import org.springlabs.libraryservice.services.KeyWordService;
import org.springlabs.libraryservice.services.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;
import java.util.List;
import java.util.stream.IntStream;

@Controller
@RequiredArgsConstructor
public class WebController {

    private final BookService bookService;
    private final UserService userService;
    private final AuthorService authorService;
    private final KeyWordService keyWordService;

    @GetMapping("/")
    public String home(Model model, Pageable pageable, BookFilterDto filter) {
        Page<BookDto> bookPage = bookService.findWithFilters(filter, pageable);
        model.addAttribute("bookPage", bookPage);

        model.addAttribute("filter", filter);

        model.addAttribute("authors", authorService.findAllAuthors());
        model.addAttribute("keywords", keyWordService.findAll());

        int totalPages = bookPage.getTotalPages();
        if (totalPages > 0) {
            List<Integer> pageNumbers = IntStream.rangeClosed(1, totalPages).boxed().toList();
            model.addAttribute("pageNumbers", pageNumbers);
        }

        return "home";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @GetMapping("/profile")
    public String profile(Model model, Principal principal) {
        if (principal == null) {
            return "redirect:/login";
        }
        User userDetails = (User) userService.loadUserByUsername(principal.getName());
        UserDto userDto = UserDto.convert(userDetails);
        model.addAttribute("user", userDto);
        return "profile";
    }
}