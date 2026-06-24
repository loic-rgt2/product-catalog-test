package com.test.backend.module.review.service;

import com.test.backend.module.review.domain.dto.ReviewDTO;
import com.test.backend.module.review.mapper.ReviewMapper;
import com.test.backend.module.review.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReviewService {

    private final ReviewRepository reviewRepository;

    private final ReviewMapper reviewMapper;

    public List<ReviewDTO> findAll() {
        return reviewMapper.reviewsToReviewsDTO(reviewRepository.findAll());
    }

    public long countAll() {
        return reviewRepository.count();
    }
}