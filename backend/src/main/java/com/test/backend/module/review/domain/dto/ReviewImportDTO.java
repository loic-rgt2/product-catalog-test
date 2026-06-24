package com.test.backend.module.review.domain.dto;

import com.test.backend.module.author.domain.dto.AuthorImportDTO;

import java.time.LocalDateTime;

public record ReviewImportDTO(Integer notation, LocalDateTime date, String comment, AuthorImportDTO author) {
}
