package com.example.IMDB.controller;

import com.example.IMDB.entity.Movie;
import com.example.IMDB.service.MovieService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

import java.util.Optional;
import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;

    
    @PostMapping
    public Movie addMovie(@RequestBody Movie movie) {
        return movieService.addMovie(movie);
    }


    @GetMapping
    public List<Movie> getAllMovies() {
        return movieService.getAllMovies();
    }


    @GetMapping("/{id}")
    public Optional<Movie> getMovieById(@PathVariable Long id) {
        return movieService.getMovieById(id);
    }


    @PutMapping("/{id}")
    public Movie updateMovie(@PathVariable Long id, @RequestBody Movie movie) {
        return movieService.updateMovie(id, movie);
    }

    
    @DeleteMapping("/{id}")
    public String deleteMovie(@PathVariable Long id) {
        movieService.deleteMovie(id);
        return "Movie deleted successfully with ID: " + id;
    }
    
    @GetMapping("/search")
    public List<Movie> searchMovies(@RequestParam String title) {
        return movieService.searchMoviesByTitle(title);
}

    @GetMapping("/genre")
    public List<Movie> getMoviesByGenre(@RequestParam String genre) {
        return movieService.getMoviesByGenre(genre);
}
   
    @GetMapping("/year")
    public List<Movie> getMoviesByReleaseYear(@RequestParam Integer releaseYear) {
        return movieService.getMoviesByReleaseYear(releaseYear);
}

    @GetMapping("/director")
    public List<Movie> getMoviesByDirector(@RequestParam String director) {
        return movieService.getMoviesByDirector(director);
}
    
    @GetMapping("/filter")
    public List<Movie> filterMovies(
        @RequestParam String genre,
        @RequestParam Integer releaseYear) {

        return movieService.getMoviesByGenreAndYear(genre, releaseYear);
}
    
    @GetMapping("/sort/year/asc")
    public List<Movie> sortMoviesByYearAsc() {
        return movieService.getMoviesSortedByYearAsc();
}// Sort Movies Oldest to Newest


    @GetMapping("/sort/year/desc")
    public List<Movie> sortMoviesByYearDesc() {
        return movieService.getMoviesSortedByYearDesc();
}// Sort Movies Newest to Oldest

    @GetMapping("/page")
    public Page<Movie> getMoviesWithPagination(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) { 

        return movieService.getMoviesWithPagination(page, size);
}
}