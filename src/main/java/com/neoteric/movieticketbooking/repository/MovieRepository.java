package com.neoteric.movieticketbooking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.neoteric.movieticketbooking.entity.Movie;

public interface MovieRepository extends JpaRepository <Movie, Long>{
    
    
    List<Movie> findByLanguage(String language);

}
