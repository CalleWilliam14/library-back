package com.cw14.library.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cw14.library.entities.Publisher;

public interface PublisherRepository extends JpaRepository<Publisher, Long> {
}
