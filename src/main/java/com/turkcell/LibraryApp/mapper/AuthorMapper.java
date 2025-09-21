package com.turkcell.LibraryApp.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.turkcell.LibraryApp.dto.request.AuthorRequestDto;
import com.turkcell.LibraryApp.dto.response.AuthorResponseDto;
import com.turkcell.LibraryApp.entity.Author;

@Component
public class AuthorMapper
{
    public List<AuthorResponseDto> toAuthorResponseDtoList(List<Author> authorList) {
        return authorList.stream()
                .map(this::toAuthorResponseDto)
                .collect(Collectors.toList());
    }
    
    public AuthorResponseDto toAuthorResponseDto(Author author) {
        if (author == null) return null;
        
        AuthorResponseDto dto = new AuthorResponseDto();
        dto.setId(author.getId());
        dto.setName(author.getName());
        dto.setLastname(author.getLastname());
        return dto;
    }
    
    public Author toAuthor(AuthorRequestDto authorRequestDto) {
        if (authorRequestDto == null) return null;
        
        Author author = new Author();
        author.setName(authorRequestDto.getName());
        author.setLastname(authorRequestDto.getLastname());
        return author;
    }
}
