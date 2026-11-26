package com.example.IMDB.service;

import com.example.IMDB.entity.Movie;
import com.example.IMDB.entity.Review;
import com.example.IMDB.entity.User;

import com.example.IMDB.repository.MovieRepository;
import com.example.IMDB.repository.ReviewRepository;
import com.example.IMDB.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final MovieRepository movieRepository;

    
    public Review addReview(String email, Long movieId, String comment) {

        if (comment == null || comment.isBlank()) {
            throw new RuntimeException("Review cannot be empty");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        Review review = new Review();

        review.setUser(user);
        review.setMovie(movie);
        review.setComment(comment);

        return reviewRepository.save(review);
    }

    
    public List<Review> getMovieReviews(Long movieId) {

        return reviewRepository.findByMovieId(movieId);
    }

    
    public Review updateReview(Long reviewId, String comment, String email) {

        if (comment == null || comment.isBlank()) {
            throw new RuntimeException("Review cannot be empty");
        }

        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        if (!review.getUser().getEmail().equals(email)) {
            throw new RuntimeException("You cannot update someone else's review");
        }

        review.setComment(comment);

        return reviewRepository.save(review);
    }

    
    public void deleteReview(Long reviewId, String email) {

        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        if (!review.getUser().getEmail().equals(email)) {
            throw new RuntimeException("You cannot delete someone else's review");
        }

        reviewRepository.delete(review);
    }

    //get reviews
    public List<Review> getUserReviews(Long userId) {

        return reviewRepository.findByUserId(userId);
    }
}