package com.example.IMDB.controller;

import com.example.IMDB.entity.Review;
import com.example.IMDB.service.ReviewService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping
    public Review addReview(
            @RequestParam Long movieId,
            @RequestParam String comment,
            Principal principal) {

        return reviewService.addReview(
                principal.getName(), movieId, comment);
    }

    @GetMapping("/movie/{movieId}")
    public List<Review> getMovieReviews(@PathVariable Long movieId) {

        return reviewService.getMovieReviews(movieId);
    }

    @PutMapping("/{reviewId}")
    public Review updateReview(
            @PathVariable Long reviewId,
            @RequestParam String comment,
            Principal principal) {

        return reviewService.updateReview(
                reviewId, comment, principal.getName());
    }

    @DeleteMapping("/{reviewId}")
    public String deleteReview(
            @PathVariable Long reviewId,
            Principal principal) {

        reviewService.deleteReview(reviewId, principal.getName());

        return "Review deleted successfully";
    }

    // get reviews
    @GetMapping("/user/{userId}")
    public List<Review> getUserReviews(@PathVariable Long userId) {

        return reviewService.getUserReviews(userId);
    }
}