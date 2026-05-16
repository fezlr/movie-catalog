package com.movie_catalog.movie.mapper;

import com.movie_catalog.movie.dto.response.MovieResponse;
import com.movie_catalog.movie.entity.MovieEntity;
import com.movie_catalog.movie.enums.Genre;
import org.springframework.stereotype.Component;

@Component
public class MovieMapper {
    public MovieResponse toResponse(MovieEntity entity, Genre genre) {
        return new MovieResponse(
                entity.getTitle(),
                entity.getDescription(),
                entity.getReleaseDate(),
                entity.getDuration(),
                genre,
                entity.getDirector()
        );
    }
}
