package com.moviecatalogue.controller;

import com.moviecatalogue.model.Movie;
import com.moviecatalogue.service.FavoriteService;
import com.moviecatalogue.service.MovieService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class MovieController {
    
    private final MovieService movieService;
    private final FavoriteService favoriteService;
    
    public MovieController(MovieService movieService, FavoriteService favoriteService) {
        this.movieService = movieService;
        this.favoriteService = favoriteService;
    }
    
    @GetMapping("/")
    public String home(Model model, @RequestParam(required = false) String search) {
        List<Movie> movies;
        String pageTitle;
        
        if (search != null && !search.trim().isEmpty()) {
            movies = movieService.searchMovies(search);
            pageTitle = "Search Results for: " + search;
        } else {
            movies = movieService.getTrendingMovies();
            pageTitle = "Trending Movies";
        }
        
        model.addAttribute("movies", movies);
        model.addAttribute("pageTitle", pageTitle);
        model.addAttribute("searchQuery", search);
        model.addAttribute("movieService", movieService);
        
        return "movies";
    }
    
    @GetMapping("/movie/{id}")
    public String movieDetail(@PathVariable Long id, Model model) {
        Movie movie = movieService.getMovieDetails(id);
        boolean isFavorite = favoriteService.isFavorite(id);
        
        model.addAttribute("movie", movie);
        model.addAttribute("isFavorite", isFavorite);
        model.addAttribute("movieService", movieService);
        
        return "movie-detail";
    }
}
