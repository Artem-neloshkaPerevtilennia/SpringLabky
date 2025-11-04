package org.springlabs.libraryservice.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springlabs.libraryservice.dto.AuthorDto;
import org.springlabs.libraryservice.models.Author;
import org.springlabs.libraryservice.repositories.AuthorRepository;

import java.util.List;
import java.util.UUID;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    @Autowired
    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public AuthorDto findById(UUID id) {
        var author = authorRepository.findById(id);
        return author.map(AuthorDto::convert).orElseGet(AuthorDto::new);
    }

    public List<AuthorDto> findAllAuthors(){
        var authors = authorRepository.findAll();
        return mapAuthorsDoDTO(authors);
    }

    public List<AuthorDto> findAllAuthorsByFirstName(String firstName){
        var authorsByFirstName = authorRepository.findAllByFirstName(firstName);
        return mapAuthorsDoDTO(authorsByFirstName);
    }

    public List<AuthorDto> findAllAuthorsBySurname(String surname){
        var authorsBySurname = authorRepository.findAllBySurname(surname);
        return mapAuthorsDoDTO(authorsBySurname);
    }

    public List<AuthorDto> findAllAuthorsByBook(UUID bookId){
        var authorsByBook = authorRepository.findAllByBook(bookId);
        return mapAuthorsDoDTO(authorsByBook);
    }

    public AuthorDto saveAuthor(AuthorDto authorDto){
        var author = AuthorDto.convertToAuthor(authorDto);
        authorRepository.save(author);
        return authorDto;
    }

    public Author deleteAuthor(UUID authorId){
        var author = authorRepository.findById(authorId);
        if(!author.isPresent()){
            throw new IllegalArgumentException("Author not found");
        }
        authorRepository.deleteById(authorId);
        return author.get();
    }

    public Author updateAuthor(AuthorDto authorDto){
        var author = authorRepository.findById(authorDto.getId());
        if(!author.isPresent()){
            throw new IllegalArgumentException("Author not found");
        }
        var authorEntity = author.get();
        authorEntity.setFirstName(authorDto.getFirstName());
        authorEntity.setSurname(authorDto.getSurname());
        return authorRepository.save(authorEntity);
    }

    private List<AuthorDto> mapAuthorsDoDTO(List<Author> authors){
        return authors.stream().map(AuthorDto::convert).toList();
    }
}
