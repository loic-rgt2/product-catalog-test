package com.test.backend.module.author.controller;

import com.test.backend.module.author.domain.dto.AuthorDTO;
import com.test.backend.module.author.service.AuthorService;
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
@RequestMapping("/api/v1/authors")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Authors", description = "Author management endpoints")
public class AuthorController {

    private final AuthorService authorService;

    @GetMapping
    @Operation(
        summary = "Get all authors",
        description = "Retrieves a complete list of all review authors"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "List of all authors successfully retrieved",
            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = AuthorDTO.class))))
    })
    public List<AuthorDTO> getAllAuthors() {
        log.info("Fetching all authors");
        return authorService.findAll();
    }
}
