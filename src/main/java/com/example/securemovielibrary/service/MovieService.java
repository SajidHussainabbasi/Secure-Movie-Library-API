package com.example.securemovielibrary.service;

import com.example.securemovielibrary.dto.MovieRequestDTO;
import com.example.securemovielibrary.dto.MovieResponseDTO;
import com.example.securemovielibrary.exception.ForbiddenActionException;
import com.example.securemovielibrary.exception.MovieNotFoundException;
import com.example.securemovielibrary.mapper.MovieMapper;
import com.example.securemovielibrary.model.Movie;
import com.example.securemovielibrary.model.Role;
import com.example.securemovielibrary.model.User;
import com.example.securemovielibrary.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final MovieMapper movieMapper;

    public MovieService(MovieRepository movieRepository, MovieMapper movieMapper) {
        this.movieRepository = movieRepository;
        this.movieMapper = movieMapper;
    }

    // -------------------------------------------------------
    // PUBLIC: Get all movies
    // -------------------------------------------------------
    public List<MovieResponseDTO> getAllMovies() {
        return movieRepository.findAll()
                .stream()
                .map(movieMapper::toResponseDto)
                .toList();
    }

    // -------------------------------------------------------
    // PUBLIC: Get single movie
    // -------------------------------------------------------
    public MovieResponseDTO getMovieById(Long movieId) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new MovieNotFoundException(movieId));

        return movieMapper.toResponseDto(movie);
    }

    // -------------------------------------------------------
    // CREATE movie (ADMIN/USER)
    // -------------------------------------------------------
    public MovieResponseDTO createMovie(MovieRequestDTO dto, User user) {
        Movie movie = movieMapper.toEntity(dto);
        movie.setOwner(user);
        Movie saved = movieRepository.save(movie);
        return movieMapper.toResponseDto(saved);
    }

    // -------------------------------------------------------
    // UPDATE movie (ADMIN/USER)
    // -------------------------------------------------------
    public MovieResponseDTO updateMovie(Long movieId, MovieRequestDTO dto, User user) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new MovieNotFoundException(movieId));

        if (user.getRole() == Role.USER && !movie.getOwner().getId().equals(user.getId())) {
            throw new ForbiddenActionException("You do not own this movie");
        }

        movie.setTitle(dto.getTitle());
        movie.setDirector(dto.getDirector());
        movie.setYear(dto.getYear());
        movie.setGenre(dto.getGenre());

        Movie updated = movieRepository.save(movie);
        return movieMapper.toResponseDto(updated);
    }

    // -------------------------------------------------------
    // DELETE movie (ADMIN/USER)
    // -------------------------------------------------------
    public void deleteMovie(Long movieId, User user) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new MovieNotFoundException(movieId));

        if (user.getRole() == Role.USER && !movie.getOwner().getId().equals(user.getId())) {
            throw new ForbiddenActionException("You do not own this movie");
        }

        movieRepository.delete(movie);
    }
}
