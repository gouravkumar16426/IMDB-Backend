package com.example.IMDB.repository;

import com.example.IMDB.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {

    List<Movie> findByTitleContainingIgnoreCase(String title);//movie ko title se search krne ke liye
    List<Movie> findByGenreIgnoreCase(String genre);//genre ke basis per filter  krne k lie

    List<Movie> findByReleaseYear(Integer releaseYear);//releese year ke baisis par movie filtering

    List<Movie> findByDirectorIgnoreCase(String director);//director se filter

    List<Movie> findByGenreIgnoreCaseAndReleaseYear(String genre, Integer releaseYear);
}