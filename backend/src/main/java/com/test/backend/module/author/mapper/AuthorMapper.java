package com.test.backend.module.author.mapper;

import com.test.backend.module.author.domain.dto.AuthorDTO;
import com.test.backend.module.author.domain.entity.Author;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AuthorMapper {

    AuthorDTO authorToAuthorDTO(Author author);

    List<AuthorDTO> authorsToAuthorsDTO(List<Author> authorList);
}
