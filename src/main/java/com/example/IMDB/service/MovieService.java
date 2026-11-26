package com.example.IMDB.service;

import com.example.IMDB.entity.Movie;
import com.example.IMDB.repository.MovieRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;

    
    public Movie addMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    
    public Optional<Movie> getMovieById(Long id) {
        return movieRepository.findById(id);
    }
    public Movie updateMovie(Long id, Movie updatedMovie) {

        Movie existingMovie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found with ID: " + id));

        existingMovie.setTitle(updatedMovie.getTitle());
        existingMovie.setDescription(updatedMovie.getDescription());
        existingMovie.setReleaseYear(updatedMovie.getReleaseYear());
        existingMovie.setGenre(updatedMovie.getGenre());
        existingMovie.setDirector(updatedMovie.getDirector());
        existingMovie.setDuration(updatedMovie.getDuration());
        existingMovie.setPosterUrl(updatedMovie.getPosterUrl());

        return movieRepository.save(existingMovie);
    }


    public void deleteMovie(Long id) {

        if (!movieRepository.existsById(id)) {
            throw new RuntimeException("Movie not found with ID: " + id);
        }

        movieRepository.deleteById(id);
    }

    
    public List<Movie> searchMoviesByTitle(String title) {
        return movieRepository.findByTitleContainingIgnoreCase(title);
}//title se search krenge

    
    public List<Movie> getMoviesByGenre(String genre) {
        return movieRepository.findByGenreIgnoreCase(genre);
}//genre ke basis par filter

    
     public List<Movie> getMoviesByReleaseYear(Integer releaseYear) {
        return movieRepository.findByReleaseYear(releaseYear);
}//release year ke basis par filteer

  
    public List<Movie> getMoviesByDirector(String director) {
        return movieRepository.findByDirectorIgnoreCase(director);
          // Filter Movies By Director
}


    public List<Movie> getMoviesByGenreAndYear(String genre, Integer releaseYear) {
        return movieRepository.findByGenreIgnoreCaseAndReleaseYear(genre, releaseYear);
        // Genre And Year ke basis par filter
}


    public List<Movie> getMoviesSortedByYearAsc() {
        return movieRepository.findAll(
            Sort.by(Sort.Direction.ASC, "releaseYear")
    );
}// movies ko sort krre hai Release Year ke basis par (Ascending)


    public List<Movie> getMoviesSortedByYearDesc() {
        return movieRepository.findAll(
            Sort.by(Sort.Direction.DESC, "releaseYear")
    );
}//descending


    public Page<Movie> getMoviesWithPagination(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        return movieRepository.findAll(pageable);
}//movies ko get krege pagination se

    public Page<Movie> getMoviesWithPaginationAndSorting(
            int page,
            int size,
            String sortBy,
            String direction) {

        Sort sort = direction.equalsIgnoreCase("asc")? Sort.by(sortBy).ascending(): Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return movieRepository.findAll(pageable);
    }//pagination+sorting ki h
}