
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/movies")
public class MovieController {

    // 1. Display all movies
    @GetMapping
    public String getAllMovies() {
        return "Displaying all movies";
    }

    // 2. Search movie by ID
    @GetMapping("/{id}")
    public String getMovieById(@PathVariable int id) {
        return "Movie ID: " + id;
    }

    // 3. Search movie by genre
    @GetMapping("/search")
    public String searchMovieByGenre(@RequestParam String genre) {
        return "Movies in Genre: " + genre;
    }

    // 4. Add a movie
    @PostMapping
    public String addMovie(@RequestBody Movie movie) {
        return "Movie added successfully: " + movie.getMovieName();
    }

    // 5. Update movie details
    @PutMapping("/{id}")
    public String updateMovie(@PathVariable int id,
                              @RequestBody Movie movie) {
        return "Movie ID " + id + " updated successfully. "
                + "Name: " + movie.getMovieName()
                + ", Director: " + movie.getDirector()
                + ", Genre: " + movie.getGenre()
                + ", Rating: " + movie.getRating();
    }

    // 6. Delete a movie
    @DeleteMapping("/{id}")
    public String deleteMovie(@PathVariable int id) {
        return "Movie ID " + id + " deleted successfully";
    }
}
