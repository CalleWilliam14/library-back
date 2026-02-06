package com.cw14.library.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import com.cw14.library.dtos.author.AuthorCreateDto;
import com.cw14.library.dtos.author.AuthorDto;
import com.cw14.library.entities.Author;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface AuthorMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "books", ignore = true)
    public Author toEntity(AuthorCreateDto authorDto);

    public AuthorDto toDto(Author author);
}
