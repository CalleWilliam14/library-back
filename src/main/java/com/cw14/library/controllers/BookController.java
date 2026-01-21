package com.cw14.library.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cw14.library.dtos.book.BookDetailDto;
import com.cw14.library.dtos.book.BookDto;
import com.cw14.library.services.BookService;

@RestController
@RequestMapping("/api/book")
public class BookController {
    private BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("{id}")
    public BookDetailDto get(@PathVariable Long id) {
        return bookService.get(id);
    }

    @GetMapping
    public List<BookDto> getAll() {
        return bookService.getAll();
    }
}
