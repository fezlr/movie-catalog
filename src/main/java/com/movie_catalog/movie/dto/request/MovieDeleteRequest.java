package com.movie_catalog.movie.dto.request;

import jakarta.validation.constraints.NotNull;

public record MovieDeleteRequest(
        @NotNull
        Long id
) {}
