package com.cw14.library.services.implementations;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cw14.library.dtos.publisher.PublisherDto;
import com.cw14.library.entities.Publisher;
import com.cw14.library.mappers.PublisherMapper;
import com.cw14.library.repositories.PublisherRepository;
import com.cw14.library.services.PublisherService;

@Service
public class PublisherServiceImpl implements PublisherService {
    private PublisherRepository publisherRepository;
    private PublisherMapper publisherMapper;

    @Autowired
    public PublisherServiceImpl(
        PublisherRepository publisherRepository,
        PublisherMapper publisherMapper
    ) {
        this.publisherRepository = publisherRepository;
        this.publisherMapper = publisherMapper;
    }

    @Override
    public PublisherDto add(PublisherDto publisherDto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'add'");
    }

    @Override
    public PublisherDto get(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'get'");
    }

    @Override
    public List<PublisherDto> getAll() {
        return getPublishers().stream().map(publisherMapper::toDto).toList();
    }

    @Override
    public PublisherDto update(Long id, PublisherDto publisherDto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public void delete(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

    @Override
    public Publisher getPublisher(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPublisher'");
    }

    @Override
    public List<Publisher> getPublishers() {
        return publisherRepository.findAll();
    }

    @Override
    public void publisherExists(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'publisherExists'");
    }
}
