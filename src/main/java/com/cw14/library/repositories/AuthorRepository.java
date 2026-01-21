package com.cw14.library.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cw14.library.entities.Author;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}
