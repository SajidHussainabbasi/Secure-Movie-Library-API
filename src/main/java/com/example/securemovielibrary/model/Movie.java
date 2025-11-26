package com.example.securemovielibrary.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "movies")
public class Movie {

    // --------------------
    // Fields
    // --------------------

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    @Size(min = 2, max = 100, message = "Title must be between 2 and 100 characters")
    @Column(nullable = false)
    private String title;

    @NotBlank(message = "Director is required")
    @Size(min = 2, max = 50, message = "Director must be between 2 and 50 characters")
    @Column(nullable = false)
    private String director;

    @NotNull(message = "Year is required")
    @Min(value = 1888, message = "Year cannot be earlier than 1888")
    @Max(value = 2100, message = "Year cannot be later than 2100")
    @Column(nullable = false)
    private Integer year;

    @NotBlank(message = "Genre is required")
    @Size(min = 3, max = 30, message = "Genre must be between 3 and 30 characters")
    @Column(nullable = false)
    private String genre;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonBackReference
    @JoinColumn(name = "user_id")
    private User owner;

    // --------------------
    // Constructors
    // --------------------

    public Movie() {
        // Default constructor for JPA
    }

    public Movie(String title, String director, Integer year, String genre, User owner) {
        this.title = title;
        this.director = director;
        this.year = year;
        this.genre = genre;
        this.owner = owner;
    }

    public Movie(Long id, String title, String director, Integer year, String genre, User owner) {
        this.id = id;
        this.title = title;
        this.director = director;
        this.year = year;
        this.genre = genre;
        this.owner = owner;
    }

    // --------------------
    // Getters & Setters
    // --------------------

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }
}
