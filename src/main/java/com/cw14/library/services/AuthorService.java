package com.cw14.library.services;

import java.util.List;

import com.cw14.library.dtos.author.AuthorCreateDto;
import com.cw14.library.dtos.author.AuthorDto;
import com.cw14.library.entities.Author;

public interface AuthorService {
    public AuthorDto add(AuthorCreateDto authorDto);

    public AuthorDto get(Long id);

    public List<AuthorDto> getAll();

    public void delete(Long id);

    Author getAuthor(Long id);

    List<Author> getAuthors();

    void authorExists(Long id);
}
