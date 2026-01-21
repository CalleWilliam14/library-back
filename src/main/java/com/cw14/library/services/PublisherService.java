package com.cw14.library.services;

import java.util.List;

import com.cw14.library.dtos.publisher.PublisherDto;
import com.cw14.library.entities.Publisher;

public interface PublisherService {
    public PublisherDto add(PublisherDto publisherDto);

    public PublisherDto get(Long id);

    public List<PublisherDto> getAll();

    public PublisherDto update(Long id, PublisherDto publisherDto);

    public void delete(Long id);

    Publisher getPublisher(Long id);

    List<Publisher> getPublishers();

    void publisherExists(Long id);
}
