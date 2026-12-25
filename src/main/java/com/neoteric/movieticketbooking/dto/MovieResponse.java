package com.neoteric.movieticketbooking.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovieResponse {

    private Long id;
    private String title;
    private String language;
    private String genre;
    private LocalDate releaseDate;
    private Integer durationInMinutes;
    private String description;

}
