package com.neoteric.movieticketbooking.mapper;

import org.springframework.stereotype.Component;

import com.neoteric.movieticketbooking.dto.MovieRequest;
import com.neoteric.movieticketbooking.dto.MovieResponse;
import com.neoteric.movieticketbooking.entity.Movie;

@Component
public class MovieMapper {

    public Movie toEntity(MovieRequest request) {
        Movie movie = new Movie();
        movie.setTitle(request.getTitle());
        movie.setLanguage(request.getLanguage());
        movie.setGenre(request.getGenre());
        movie.setReleaseDate(request.getReleaseDate());
        movie.setDurationInMinutes(request.getDurationInMinutes());
        movie.setDescription(request.getDescription());
        return movie;
    }

    public void updateEntity(Movie movie, MovieRequest request) {
        movie.setTitle(request.getTitle());
        movie.setLanguage(request.getLanguage());
        movie.setGenre(request.getGenre());
        movie.setReleaseDate(request.getReleaseDate());
        movie.setDurationInMinutes(request.getDurationInMinutes());
        movie.setDescription(request.getDescription());
    }

    public MovieResponse toResponse(Movie movie) {
        MovieResponse response = new MovieResponse();
        response.setId(movie.getId());
        response.setTitle(movie.getTitle());
        response.setLanguage(movie.getLanguage());
        response.setGenre(movie.getGenre());
        response.setReleaseDate(movie.getReleaseDate());
        response.setDurationInMinutes(movie.getDurationInMinutes());
        response.setDescription(movie.getDescription());
        return response;
    }
}
