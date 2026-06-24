package com.test.backend.module.review.controller;

import com.test.backend.module.review.domain.dto.ReviewDTO;
import com.test.backend.module.review.service.ReviewService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reviews")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Reviews", description = "Review management endpoints")
public class ReviewController {

    private final ReviewService reviewService;

    @GetMapping
    @Operation(
        summary = "Get all reviews",
        description = "Retrieves a complete list of all product reviews"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "List of all reviews successfully retrieved",
            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ReviewDTO.class))))
    })
    public List<ReviewDTO> getAllReviews() {
        log.info("Fetching all reviews");
        return reviewService.findAll();
    }

    @GetMapping("/count")
    @Operation(
        summary = "Count all reviews",
        description = "Returns the total number of reviews"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Review count successfully retrieved",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = Long.class)))
    })
    public Long countReviews() {
        log.info("Counting all reviews");
        return reviewService.countAll();
    }
}
