package com.example.securemovielibrary.repository;

import com.example.securemovielibrary.model.Movie;
import com.example.securemovielibrary.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

    // Find all movies belonging to a specific user
    List<Movie> findByOwner(User owner);

    // Optional: find movies by genre
    List<Movie> findByGenre(String genre);

    // Optional: search by title containing keyword
    List<Movie> findByTitleContainingIgnoreCase(String title);
}

