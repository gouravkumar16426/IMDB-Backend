package com.example.IMDB.controller;

import com.example.IMDB.entity.Rating;
import com.example.IMDB.service.RatingService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/ratings")
@RequiredArgsConstructor
public class RatingController {

    private final RatingService ratingService;

    
    
    @PostMapping
    public Rating addRating(
            @RequestParam Long movieId,
            @RequestParam Integer rating,
            Principal principal) {

        return ratingService.addRating(
            principal.getName(),
            movieId,
            rating
    );
}


    @PutMapping("/{ratingId}")
    public Rating updateRating(
            @PathVariable Long ratingId,
            @RequestParam Integer rating,
            Principal principal) {

        return ratingService.updateRating(
                ratingId, rating, principal.getName());
    }

    
    @DeleteMapping("/{ratingId}")
    public String deleteRating(
            @PathVariable Long ratingId,
            Principal principal) {

        ratingService.deleteRating(ratingId, principal.getName());

        return "Rating deleted successfully";
    }

    //get movie ratings
    @GetMapping("/movie/{movieId}")
    public List<Rating> getMovieRatings(@PathVariable Long movieId) {

        return ratingService.getMovieRatings(movieId);
    }

    // kisi movie ki average rating
    @GetMapping("/movie/{movieId}/average")
    public Double getAverageRating(@PathVariable Long movieId) {

        return ratingService.getAverageRating(movieId);
    }

    //get user ratings
    @GetMapping("/user/{userId}")
    public List<Rating> getUserRatings(@PathVariable Long userId) {

        return ratingService.getUserRatings(userId);
    }
}