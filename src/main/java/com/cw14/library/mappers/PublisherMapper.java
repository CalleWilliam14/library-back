package com.cw14.library.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import com.cw14.library.dtos.publisher.PublisherDto;
import com.cw14.library.entities.Publisher;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PublisherMapper {

    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "books", ignore = true)
    public Publisher toEntity(PublisherDto publisherDto);

    public PublisherDto toDto(Publisher publisher);
}
