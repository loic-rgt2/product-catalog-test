package com.test.backend.module.product.domain.dto;

import com.test.backend.module.review.domain.dto.ReviewImportDTO;

import java.math.BigDecimal;
import java.util.List;

public record ProductImportDTO(String reference, String name, String description, BigDecimal price, String currency,
        Integer stock, List<ReviewImportDTO> reviews) {
}
