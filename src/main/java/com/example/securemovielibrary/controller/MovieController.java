package com.example.securemovielibrary.controller;

import com.example.securemovielibrary.dto.MovieRequestDTO;
import com.example.securemovielibrary.dto.MovieResponseDTO;
import com.example.securemovielibrary.model.User;
import com.example.securemovielibrary.service.MovieService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    // -------------------------------------------------------
    // GET /movies → PUBLIC
    // -------------------------------------------------------
    @GetMapping
    public List<MovieResponseDTO> getAllMovies() {
        return movieService.getAllMovies();
    }

    // -------------------------------------------------------
    // GET /movies/{id} → PUBLIC
    // -------------------------------------------------------
    @GetMapping("/{id}")
    public MovieResponseDTO getMovieById(@PathVariable Long id) {
        return movieService.getMovieById(id);
    }

    // -------------------------------------------------------
    // POST /movies → USER & ADMIN
    // -------------------------------------------------------
    @PostMapping
    public ResponseEntity<?> createMovie(
            @Valid @RequestBody MovieRequestDTO dto,
            @AuthenticationPrincipal User user
    ) {
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Missing or invalid token");
        }
        MovieResponseDTO created = movieService.createMovie(dto, user);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // -------------------------------------------------------
    // PUT /movies/{id} → USER & ADMIN
    // -------------------------------------------------------
    @PutMapping("/{id}")
    public ResponseEntity<?> updateMovie(
            @PathVariable Long id,
            @Valid @RequestBody MovieRequestDTO dto,
            @AuthenticationPrincipal User user
    ) {
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Missing or invalid token");
        }
        MovieResponseDTO updated = movieService.updateMovie(id, dto, user);
        return ResponseEntity.ok(updated);
    }

    // -------------------------------------------------------
    // DELETE /movies/{id} → USER & ADMIN
    // -------------------------------------------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMovie(
            @PathVariable Long id,
            @AuthenticationPrincipal User user
    ) {
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Missing or invalid token");
        }
        movieService.deleteMovie(id, user);
        return ResponseEntity.ok("Movie deleted successfully");
    }
}
