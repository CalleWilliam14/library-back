package com.cw14.library.services;

import java.util.List;

import com.cw14.library.dtos.book.BookCreateDto;
import com.cw14.library.dtos.book.BookDetailDto;
import com.cw14.library.dtos.book.BookDto;
import com.cw14.library.entities.Book;

public interface BookService {
    public BookDetailDto add(BookCreateDto bookCreateDto);

    public BookDetailDto get(Long id);

    public List<BookDto> getAll();

    public void delete(Long id);

    Book getBook(Long id);

    List<Book> getBooks();

    void bookExists(Long id);
}
