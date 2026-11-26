package com.example.IMDB.service;

import com.example.IMDB.entity.Movie;
import com.example.IMDB.entity.Rating;
import com.example.IMDB.entity.User;

import com.example.IMDB.repository.MovieRepository;
import com.example.IMDB.repository.RatingRepository;
import com.example.IMDB.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RatingService {

    private final RatingRepository ratingRepository;
    private final UserRepository userRepository;
    private final MovieRepository movieRepository;

   // Add Rating
public Rating addRating(String email, Long movieId, Integer ratingValue) {

    if (ratingValue == null || ratingValue < 1 || ratingValue > 10) {
        throw new RuntimeException("Rating must be between 1 and 10");
    }

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    Movie movie = movieRepository.findById(movieId)
            .orElseThrow(() -> new RuntimeException("Movie not found"));

    if (ratingRepository.findByUserIdAndMovieId(user.getId(), movieId).isPresent()) {
        throw new RuntimeException("User has already rated this movie");
    }

    Rating rating = new Rating();

    rating.setUser(user);
    rating.setMovie(movie);
    rating.setRating(ratingValue);

    return ratingRepository.save(rating);
}

    
    public Rating updateRating(Long ratingId, Integer ratingValue, String email) {

        if (ratingValue == null || ratingValue < 1 || ratingValue > 10) {
            throw new RuntimeException("Rating must be between 1 and 10");
        }

        Rating rating = ratingRepository.findById(ratingId)
                .orElseThrow(() -> new RuntimeException("Rating not found"));

        if (!rating.getUser().getEmail().equals(email)) {
            throw new RuntimeException("You cannot update someone else's rating");
        }

        rating.setRating(ratingValue);

        return ratingRepository.save(rating);
    }

    
    public void deleteRating(Long ratingId, String email) {

        Rating rating = ratingRepository.findById(ratingId)
                .orElseThrow(() -> new RuntimeException("Rating not found"));

        if (!rating.getUser().getEmail().equals(email)) {
            throw new RuntimeException("You cannot delete someone else's rating");
        }

        ratingRepository.delete(rating);
    }

    
    public List<Rating> getMovieRatings(Long movieId) {

        return ratingRepository.findByMovieId(movieId);
    }

    
    public Double getAverageRating(Long movieId) {

        List<Rating> ratings = ratingRepository.findByMovieId(movieId);

        if (ratings.isEmpty()) {
            return 0.0;
        }

        return ratings.stream()
                .mapToInt(Rating::getRating)
                .average()
                .orElse(0.0);
    }

    
    public List<Rating> getUserRatings(Long userId) {

        return ratingRepository.findByUserId(userId);
    }
}