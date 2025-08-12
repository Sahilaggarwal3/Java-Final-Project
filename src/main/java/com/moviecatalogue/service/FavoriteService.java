package com.moviecatalogue.service;

import com.moviecatalogue.model.FavoriteMovie;
import com.moviecatalogue.model.Movie;
import com.moviecatalogue.repository.FavoriteMovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FavoriteService {
    
    private final FavoriteMovieRepository favoriteMovieRepository;
    
    public FavoriteService(FavoriteMovieRepository favoriteMovieRepository) {
        this.favoriteMovieRepository = favoriteMovieRepository;
    }
    
    public void addToFavorites(Movie movie) {
        if (!favoriteMovieRepository.existsByMovieId(movie.getId())) {
            FavoriteMovie favorite = new FavoriteMovie(movie);
            favoriteMovieRepository.save(favorite);
        }
    }
    
    public void removeFromFavorites(Long movieId) {
        favoriteMovieRepository.deleteById(movieId);
    }
    
    public List<FavoriteMovie> getAllFavorites() {
        return favoriteMovieRepository.findAll();
    }
    
    public boolean isFavorite(Long movieId) {
        return favoriteMovieRepository.existsByMovieId(movieId);
    }
}