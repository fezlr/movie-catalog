package com.movie_catalog.movie.service;

import com.movie_catalog.movie.dto.request.MovieDeleteRequest;
import com.movie_catalog.movie.dto.request.MovieRequest;
import com.movie_catalog.movie.dto.response.MovieResponse;
import com.movie_catalog.movie.entity.MovieEntity;
import com.movie_catalog.movie.mapper.MovieMapper;
import com.movie_catalog.movie.repository.MovieRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@RequiredArgsConstructor
@Service
public class MovieService {
    private final MovieMapper movieMapper;
    private final MovieRepository movieRepository;

    @Transactional
    public MovieResponse create(MovieRequest request) {
        log.info("Called create method with BODY = {}", request);
        var entity = MovieEntity.builder()
                .title(request.title())
                .description(request.description())
                .releaseDate(request.releaseDate())
                .duration(request.duration())
                .genre(request.genre())
                .director(request.director())
                .build();
        return movieMapper.toResponse(movieRepository.save(entity), request.genre());
    }

    @Transactional
    public void delete(MovieDeleteRequest request) {
        var entity = movieRepository
                .findById(request.id())
                .orElseThrow(
                        () -> new EntityNotFoundException("Transport not found"));

        movieRepository.deleteById(request.id());
    }

    @Transactional
    public MovieResponse update(MovieRequest request) {
        var entity = movieRepository.findById(request.id()).orElseThrow(() -> new IllegalStateException("Transport is not found"));

        entity.setTitle(request.title());
        entity.setDescription(request.description());
        entity.setReleaseDate(request.releaseDate());
        entity.setDuration(request.duration());
        entity.setGenre(request.genre());
        entity.setDirector(request.director());

        return movieMapper.toResponse(movieRepository.save(entity), request.genre());
    }
}
