package com.cw14.library.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cw14.library.entities.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
}
