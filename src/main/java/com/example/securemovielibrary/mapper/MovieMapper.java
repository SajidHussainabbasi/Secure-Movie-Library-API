package com.example.securemovielibrary.mapper;

import com.example.securemovielibrary.dto.MovieRequestDTO;
import com.example.securemovielibrary.dto.MovieResponseDTO;
import com.example.securemovielibrary.model.Movie;
import org.springframework.stereotype.Component;

@Component
public class MovieMapper {

    // Convert DTO → Entity (used for create/update)
    public Movie toEntity(MovieRequestDTO dto) {
        Movie movie = new Movie();
        movie.setTitle(dto.getTitle());
        movie.setDirector(dto.getDirector());
        movie.setYear(dto.getYear());
        movie.setGenre(dto.getGenre());
        return movie;
    }

    // Convert Entity → DTO (used for returning to client)
    public MovieResponseDTO toResponseDto(Movie movie) {
        MovieResponseDTO dto = new MovieResponseDTO();
        dto.setId(movie.getId());
        dto.setTitle(movie.getTitle());
        dto.setDirector(movie.getDirector());
        dto.setYear(movie.getYear());
        dto.setGenre(movie.getGenre());
        return dto;
    }
}

