package com.movie_catalog.common.exception;

public record ErrorResponseDto(
        int status,

        String error,

        String message,

        String timestamp
) {
}
