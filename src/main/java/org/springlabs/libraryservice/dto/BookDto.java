package org.springlabs.libraryservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springlabs.libraryservice.models.Book;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Setter
public class BookDto {
    private UUID id;
    private String title;
    private LocalDate publishedDate;
    private List<AuthorDto> authors;
    private List<KeyWordDto> keywords;

    public static BookDto convert(Book book) {
        BookDto bookDto = new BookDto();
        bookDto.setId(book.getId());
        bookDto.setTitle(book.getTitle());
        bookDto.setPublishedDate(book.getPublishedDate());

        var bookAuthors = book.getAuthors();
        var bookAuthorsDtos = bookAuthors.stream().map(AuthorDto::convert).toList();

        var keyWords = book.getKeyWords();
        var bookKeyWordsDtos = keyWords.stream().map(KeyWordDto::convert).toList();

        bookDto.setAuthors(bookAuthorsDtos);
        bookDto.setKeywords(bookKeyWordsDtos);
        return bookDto;
    }

    public static Book convert(BookDto bookDto) {
        Book book = new Book();
        book.setTitle(bookDto.getTitle());
        book.setPublishedDate(bookDto.getPublishedDate());
        return book;
    }
}
