package org.springlabs.libraryservice.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springlabs.libraryservice.dto.KeyWordDto;
import org.springlabs.libraryservice.models.KeyWord;
import org.springlabs.libraryservice.repositories.KeyWordRepository;

import java.util.List;
import java.util.UUID;

@Service
public class KeyWordService {

    private final KeyWordRepository keyWordRepository;

    @Autowired
    public KeyWordService(KeyWordRepository keyWordRepository) {
        this.keyWordRepository = keyWordRepository;
    }

    public List<KeyWordDto> findAll() {
        return keyWordRepository.findAll().stream().map(KeyWordDto::convert).toList();
    }

    public KeyWordDto findById(UUID id) {
        var keyword = keyWordRepository.findById(id);
        return keyword.map(KeyWordDto::convert).orElseGet(KeyWordDto::new);
    }

    public KeyWordDto save(KeyWordDto keyWordDto) {
        KeyWord keyWord = new KeyWord();
        keyWord.setWord(keyWordDto.getKeyword());
        this.keyWordRepository.save(keyWord);
        return keyWordDto;
    }
}
