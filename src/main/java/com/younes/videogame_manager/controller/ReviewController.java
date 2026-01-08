package com.younes.videogame_manager.controller;

import com.younes.videogame_manager.entity.Review;
import com.younes.videogame_manager.repository.ReviewRepository;
import com.younes.videogame_manager.repository.VideoGameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = "*")
public class ReviewController {
    
    @Autowired
    private ReviewRepository reviewRepository;
    
    @Autowired
    private VideoGameRepository videoGameRepository;
    
    @GetMapping
    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Review> getReviewById(@PathVariable Long id) {
        return reviewRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/videogame/{videoGameId}")
    public List<Review> getReviewsByVideoGame(@PathVariable Long videoGameId) {
        return reviewRepository.findByVideoGameId(videoGameId);
    }
    
    @PostMapping("/videogame/{videoGameId}")
    public ResponseEntity<Review> createReview(@PathVariable Long videoGameId, @RequestBody Review review) {
        return videoGameRepository.findById(videoGameId)
                .map(videoGame -> {
                    review.setVideoGame(videoGame);
                    review.setDate(new Date());
                    return ResponseEntity.ok(reviewRepository.save(review));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Review> updateReview(@PathVariable Long id, @RequestBody Review reviewDetails) {
        return reviewRepository.findById(id)
                .map(review -> {
                    review.setAuthorName(reviewDetails.getAuthorName());
                    review.setRating(reviewDetails.getRating());
                    review.setComment(reviewDetails.getComment());
                    return ResponseEntity.ok(reviewRepository.save(review));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReview(@PathVariable Long id) {
        if (reviewRepository.existsById(id)) {
            reviewRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
