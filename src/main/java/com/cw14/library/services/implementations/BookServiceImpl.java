package com.cw14.library.services.implementations;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cw14.library.dtos.book.BookCreateDto;
import com.cw14.library.dtos.book.BookDetailDto;
import com.cw14.library.dtos.book.BookDto;
import com.cw14.library.entities.Author;
import com.cw14.library.entities.Book;
import com.cw14.library.entities.Publisher;
import com.cw14.library.exceptions.NotFoundException;
import com.cw14.library.mappers.BookMapper;
import com.cw14.library.repositories.AuthorRepository;
import com.cw14.library.repositories.BookRepository;
import com.cw14.library.repositories.PublisherRepository;
import com.cw14.library.services.BookService;

@Service
public class BookServiceImpl implements BookService {
    private BookRepository bookRepository;
    private AuthorRepository authorRepository;
    private PublisherRepository publisherRepository;
    private BookMapper bookMapper;

    public BookServiceImpl(
        BookRepository bookRepository,
        AuthorRepository authorRepository,
        PublisherRepository publisherRepository,
        BookMapper bookMapper
    ) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.publisherRepository = publisherRepository;
        this.bookMapper = bookMapper;
    }

    @Override
    public BookDetailDto add(BookCreateDto bookCreateDto) {
        Publisher publisher = publisherRepository.findById(bookCreateDto.getPublisherId())
            .orElseThrow(() -> new NotFoundException("Publisher doesn't exists"));

        List<Author> authors = authorRepository.findAllById(bookCreateDto.getAuthorIds());
        
        if (authors.size() == 0 || authors.size() != bookCreateDto.getAuthorIds().size())
            throw new NotFoundException("One of the authors was not found");

        Book book = bookMapper.toEntity(bookCreateDto);

        book.setAuthors(new HashSet<>(authors));
        book.setPublisher(publisher);

        book = bookRepository.save(book);

        return bookMapper.toDetailDto(book);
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
    public void delete(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

    @Override
    public Book getBook(Long id) {
        Optional<Book> optional = bookRepository.findById(id);

        if (optional.isEmpty())
            throw new NotFoundException("Book with ID " + id + " doesn't exists");

        return optional.get();
    }

    @Override
    public List<Book> getBooks() {
        return bookRepository.findAll();
    }

    @Override
    public void bookExists(Long id) {
        if (bookRepository.existsById(id))
            throw new NotFoundException("Book with ID " + id + " doesn't exists");
    }
}
