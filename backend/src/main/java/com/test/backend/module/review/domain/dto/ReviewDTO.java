package com.test.backend.module.review.domain.dto;

import com.test.backend.module.author.domain.dto.AuthorDTO;
import com.test.backend.module.product.domain.dto.ProductDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReviewDTO {

    private Integer notation;

    private String comment;

    private LocalDateTime reviewDate;

    private ProductDTO product;

    private AuthorDTO author;
}
