package com.cw14.library.services.implementations;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cw14.library.dtos.book.BookDetailDto;
import com.cw14.library.dtos.book.BookDto;
import com.cw14.library.entities.Book;
import com.cw14.library.mappers.BookMapper;
import com.cw14.library.repositories.BookRepository;
import com.cw14.library.services.BookService;

@Service
public class BookServiceImpl implements BookService {
    private BookRepository bookRepository;
    private BookMapper bookMapper;

    public BookServiceImpl(
        BookRepository bookRepository,
        BookMapper bookMapper
    ) {
        this.bookRepository = bookRepository;
        this.bookMapper = bookMapper;
    }

    @Override
    public BookDto add(BookDto bookDto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'add'");
    }

    @Override
    public BookDetailDto get(Long id) {
        return bookMapper.toDetailDto(getBook(id));
    }

    @Override
    public List<BookDto> getAll() {
        return getBooks().stream().map(bookMapper::toDto).toList();
    }

    @Override
    public BookDto update(Long id, BookDto bookDto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public void delete(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

    @Override
    public Book getBook(Long id) {
        Optional<Book> optional = bookRepository.findById(id);

        if (optional.isEmpty())
            throw new RuntimeException("Book with ID " + id + " doesn't exists");

        return optional.get();
    }

    @Override
    public List<Book> getBooks() {
        return bookRepository.findAll();
    }

    @Override
    public void bookExists(Long id) {
        if (bookRepository.existsById(id))
            throw new RuntimeException("Book with ID " + id + " doesn't exists");
    }
}
