package com.test.backend.module.review.mapper;

import com.test.backend.module.review.domain.dto.ReviewDTO;
import com.test.backend.module.review.domain.entity.Review;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ReviewMapper {

    ReviewDTO reviewToReviewDTO(Review review);

    List<ReviewDTO> reviewsToReviewsDTO(List<Review> reviews);
}
