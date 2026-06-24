package com.test.backend.module.product.controller;

import com.test.backend.module.product.domain.dto.ProductDTO;
import com.test.backend.module.product.service.ProductService;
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
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Products", description = "Product management endpoints")
public class ProductController {

    private final ProductService productService;

    @GetMapping
    @Operation(
        summary = "Get all products",
        description = "Retrieves a complete list of all products in the catalogue"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "List of all products successfully retrieved",
            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductDTO.class))))
    })
    public List<ProductDTO> getAllProducts() {
        log.info("Fetching all products");
        return productService.findAll();
    }

    @GetMapping("/count")
    @Operation(
        summary = "Count all products",
        description = "Returns the total number of products in the catalogue"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Product count successfully retrieved",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = Long.class)))
    })
    public Long countProducts() {
        log.info("Counting all products");
        return productService.countAll();
    }

    @GetMapping("/most-appreciated")
    @Operation(
        summary = "Get most appreciated products",
        description = "Retrieves the top 5 products with the highest number of positive reviews (notation > 3)"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "List of most appreciated products successfully retrieved",
            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductDTO.class))))
    })
    public List<ProductDTO> getMostAppreciatedProducts() {
        log.info("Fetching most appreciated products");
        return productService.findMostAppreciatedProducts();
    }

    @GetMapping("/lowest-rated")
    @Operation(
        summary = "Get lowest-rated products",
        description = "Retrieves the top 5 products with the lowest average review ratings (average notation < 3)"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "List of lowest-rated products successfully retrieved",
            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductDTO.class))))
    })
    public List<ProductDTO> getLowestRatedProducts() {
        log.info("Fetching lowest-rated products");
        return productService.findLowestRatedProducts();
    }
}
