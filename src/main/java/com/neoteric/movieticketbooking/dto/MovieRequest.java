package com.neoteric.movieticketbooking.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovieRequest {

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Language is required")
    private String language;

    @NotBlank(message = "Genre is required")
    private String genre;

   @NotNull(message = "Release date is required")
    private LocalDate releaseDate;

    @NotNull(message = "Duration in minutes is required")
    @Positive(message = "Duration must be more than 0")
    private Integer durationInMinutes;

    @Size(max = 1000, message = "Description is too long")
    private String description;




}
