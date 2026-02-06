package com.cw14.library.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import com.cw14.library.dtos.book.BookCreateDto;
import com.cw14.library.dtos.book.BookDetailDto;
import com.cw14.library.dtos.book.BookDto;
import com.cw14.library.entities.Book;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    uses = {
        AuthorMapper.class,
        PublisherMapper.class
    }
)
public interface BookMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "authors", ignore = true)
    @Mapping(target = "publisher", ignore = true)
    public Book toEntity(BookCreateDto bookCreateDto);

    public BookDto toDto(Book book);

    public BookDetailDto toDetailDto(Book book);
}
