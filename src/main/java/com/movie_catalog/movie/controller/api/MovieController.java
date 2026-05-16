package com.movie_catalog.movie.controller.api;

import com.movie_catalog.movie.dto.request.MovieDeleteRequest;
import com.movie_catalog.movie.dto.request.MovieRequest;
import com.movie_catalog.movie.dto.response.MovieResponse;
import com.movie_catalog.movie.service.MovieService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RequestMapping("/api/v1/movie")
@RestController
public class MovieController {
    private final MovieService movieService;

    @PostMapping("/create")
    public ResponseEntity<MovieResponse> create(@Valid @RequestBody MovieRequest request) {
        return ResponseEntity.ok(movieService.create(request));
    }

    @PatchMapping("/update")
    public ResponseEntity<MovieResponse> update(@Valid @RequestBody MovieRequest request) {
        return ResponseEntity.ok(movieService.update(request));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<Void> delete(@Valid @RequestBody MovieDeleteRequest request) {
        movieService.delete(request);
        return ResponseEntity.ok().build();
    }
}