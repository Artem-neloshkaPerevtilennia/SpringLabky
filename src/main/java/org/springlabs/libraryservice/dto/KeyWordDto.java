package org.springlabs.libraryservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springlabs.libraryservice.models.KeyWord;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class KeyWordDto {
    private UUID id;
    private String keyword;

    public static KeyWordDto convert(KeyWord keyword) {
        KeyWordDto keyWordDto = new KeyWordDto();
        keyWordDto.setKeyword(keyword.getWord());
        return keyWordDto;
    }
}
