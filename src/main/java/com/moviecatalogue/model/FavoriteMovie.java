package com.moviecatalogue.model;

import jakarta.persistence.*;

@Entity
@Table(name = "favorite_movies")
public class FavoriteMovie {
    @Id
    private Long movieId;
    
    @Column(nullable = false)
    private String title;
    
    @Column(length = 2000)
    private String overview;
    
    private String posterPath;
    private String releaseDate;
    private Double voteAverage;
    
    // Constructors
    public FavoriteMovie() {}
    
    public FavoriteMovie(Movie movie) {
        this.movieId = movie.getId();
        this.title = movie.getTitle();
        this.overview = movie.getOverview();
        this.posterPath = movie.getPosterPath();
        this.releaseDate = movie.getReleaseDate();
        this.voteAverage = movie.getVoteAverage();
    }
    
    // Getters and Setters
    public Long getMovieId() { return movieId; }
    public void setMovieId(Long movieId) { this.movieId = movieId; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getOverview() { return overview; }
    public void setOverview(String overview) { this.overview = overview; }
    
    public String getPosterPath() { return posterPath; }
    public void setPosterPath(String posterPath) { this.posterPath = posterPath; }
    
    public String getReleaseDate() { return releaseDate; }
    public void setReleaseDate(String releaseDate) { this.releaseDate = releaseDate; }
    
    public Double getVoteAverage() { return voteAverage; }
    public void setVoteAverage(Double voteAverage) { this.voteAverage = voteAverage; }
}