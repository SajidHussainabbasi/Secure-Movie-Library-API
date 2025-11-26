package com.example.securemovielibrary.dto;

import jakarta.validation.constraints.*;

public class MovieRequestDTO {

    @NotBlank(message = "Title is required")
    @Size(min = 2, max = 100, message = "Title must be 2–100 characters")
    private String title;

    @NotBlank(message = "Director is required")
    @Size(min = 2, max = 50, message = "Director must be 2–50 characters")
    private String director;

    @NotNull(message = "Year is required")
    @Min(value = 1888, message = "Year must be after 1888")
    @Max(value = 2100, message = "Year must be before 2100")
    private Integer year;

    @NotBlank(message = "Genre is required")
    @Size(min = 3, max = 30, message = "Genre must be 3–30 characters")
    private String genre;

    // --- Getters & Setters ---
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
}
