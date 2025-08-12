package com.moviecatalogue.service;

import com.moviecatalogue.model.Movie;
import com.moviecatalogue.model.MovieResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class MovieService {
    
    private final RestTemplate restTemplate;
    
    @Value("${tmdb.api.key}")
    private String apiKey;
    
    @Value("${tmdb.api.base-url}")
    private String baseUrl;
    
    public MovieService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
    
    public List<Movie> getTrendingMovies() {
        String url = String.format("%s/trending/movie/week?api_key=%s", baseUrl, apiKey);
        MovieResponse response = restTemplate.getForObject(url, MovieResponse.class);
        return response != null ? response.getResults() : List.of();
    }
    
    public List<Movie> searchMovies(String query) {
        if (query == null || query.trim().isEmpty()) {
            return getTrendingMovies();
        }
        
        String url = String.format("%s/search/movie?api_key=%s&query=%s", 
                                 baseUrl, apiKey, query);
        MovieResponse response = restTemplate.getForObject(url, MovieResponse.class);
        return response != null ? response.getResults() : List.of();
    }
    
    public Movie getMovieDetails(Long movieId) {
        String url = String.format("%s/movie/%d?api_key=%s", baseUrl, movieId, apiKey);
        return restTemplate.getForObject(url, Movie.class);
    }
    
    public String getImageUrl(String posterPath) {
        if (posterPath == null || posterPath.isEmpty()) {
            return "/images/no-poster.jpg"; // Fallback image
        }
        return "https://image.tmdb.org/t/p/w500" + posterPath;
    }
}
