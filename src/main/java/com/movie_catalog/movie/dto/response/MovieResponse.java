package com.movie_catalog.movie.dto.response;

import com.movie_catalog.movie.enums.Genre;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public record MovieResponse(
        @NotBlank
        String title,

        @NotBlank
        String description,

        LocalDate releaseDate,

        @NotBlank
        Integer duration,

        Genre genre,

        @NotBlank
        String director
) {
}