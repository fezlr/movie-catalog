package com.movie_catalog.movie.controller.page;

import com.movie_catalog.movie.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@RequiredArgsConstructor
@Controller
public class MoviePageController {
    private final MovieRepository movieRepository;

    @GetMapping("/movie")
    public String transportPage(Model model) {
        var movies = movieRepository.findAll();
        model.addAttribute("movies", movies);
        return "/movie";
    }
}