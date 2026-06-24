package com.test.backend.module.author.service;

import com.test.backend.module.author.domain.dto.AuthorDTO;
import com.test.backend.module.author.mapper.AuthorMapper;
import com.test.backend.module.author.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AuthorService {

    private final AuthorRepository authorRepository;

    private final AuthorMapper authorMapper;

    public List<AuthorDTO> findAll() {
        return authorMapper.authorsToAuthorsDTO(authorRepository.findAll());
    }
}
