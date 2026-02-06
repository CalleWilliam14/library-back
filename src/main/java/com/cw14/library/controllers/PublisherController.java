package com.cw14.library.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cw14.library.dtos.publisher.PublisherCreateDto;
import com.cw14.library.dtos.publisher.PublisherDto;
import com.cw14.library.services.PublisherService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/publisher")
public class PublisherController {
    private PublisherService publisherService;

    @Autowired
    public PublisherController(PublisherService publisherService) {
        this.publisherService = publisherService;
    }

    @PostMapping
    public ResponseEntity<PublisherDto> add(@Valid @RequestBody PublisherCreateDto publisherCreateDto) {
        PublisherDto publisherDto = publisherService.add(publisherCreateDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(publisherDto);
    }

    @GetMapping
    public List<PublisherDto> getAll() {
        return publisherService.getAll();
    }
}
