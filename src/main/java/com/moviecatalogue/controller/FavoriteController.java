package com.moviecatalogue.controller;

import com.moviecatalogue.model.Movie;
import com.moviecatalogue.service.FavoriteService;
import com.moviecatalogue.service.MovieService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class FavoriteController {
    
    private final FavoriteService favoriteService;
    private final MovieService movieService;
    
    public FavoriteController(FavoriteService favoriteService, MovieService movieService) {
        this.favoriteService = favoriteService;
        this.movieService = movieService;
    }
    
    @GetMapping("/favorites")
    public String favorites(Model model) {
        model.addAttribute("favorites", favoriteService.getAllFavorites());
        model.addAttribute("movieService", movieService);
        return "favorites";
    }
    
    @PostMapping("/favorites/add/{movieId}")
    public String addToFavorites(@PathVariable Long movieId, RedirectAttributes redirectAttributes) {
        try {
            Movie movie = movieService.getMovieDetails(movieId);
            favoriteService.addToFavorites(movie);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Movie added to favorites successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Failed to add movie to favorites.");
        }
        
        return "redirect:/movie/" + movieId;
    }
    
    @PostMapping("/favorites/remove/{movieId}")
    public String removeFromFavorites(@PathVariable Long movieId, RedirectAttributes redirectAttributes) {
        try {
            favoriteService.removeFromFavorites(movieId);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Movie removed from favorites successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Failed to remove movie from favorites.");
        }
        
        return "redirect:/favorites";
    }
    
    @PostMapping("/favorites/toggle/{movieId}")
    public String toggleFavorite(@PathVariable Long movieId, RedirectAttributes redirectAttributes) {
        try {
            if (favoriteService.isFavorite(movieId)) {
                favoriteService.removeFromFavorites(movieId);
                redirectAttributes.addFlashAttribute("successMessage", 
                    "Movie removed from favorites!");
            } else {
                Movie movie = movieService.getMovieDetails(movieId);
                favoriteService.addToFavorites(movie);
                redirectAttributes.addFlashAttribute("successMessage", 
                    "Movie added to favorites!");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Failed to update favorites.");
        }
        
        return "redirect:/movie/" + movieId;
    }
}