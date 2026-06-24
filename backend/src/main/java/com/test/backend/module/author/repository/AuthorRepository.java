package com.test.backend.module.author.repository;

import com.test.backend.module.author.domain.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}
