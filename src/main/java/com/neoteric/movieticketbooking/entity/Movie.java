package com.neoteric.movieticketbooking.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name= "movies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String language;

    @Column
    private  LocalDate releaseDate;

    @Column(nullable = false)
   private Integer durationInMinutes;

    @Column(nullable = false)
    private String genre;

   @Column(length = 1000)
   private String description;

}
