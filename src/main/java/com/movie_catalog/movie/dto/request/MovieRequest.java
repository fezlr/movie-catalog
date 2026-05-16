package com.movie_catalog.movie.dto.request;

import com.movie_catalog.movie.enums.Genre;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record MovieRequest(
        @NotNull
        Long id,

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
