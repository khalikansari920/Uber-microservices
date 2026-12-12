package org.example.uberreviewservice.service;

import jakarta.transaction.Transactional;
import org.example.uberreviewservice.models.Review;
import org.example.uberreviewservice.repository.ReviewRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ReviewService {
    ReviewRepository reviewRepository;

    ReviewService(ReviewRepository reviewRepository){
        this.reviewRepository=reviewRepository;
    }

    @Transactional
    public Review createReview(Review review){
         return reviewRepository.save(Review.builder()
                .booking(review.getBooking())
                .content(review.getContent())
                .rating(review.getRating())
                .build());
    }

    @Transactional
    public Optional<Review> returnReview(long id){
        return reviewRepository.findById(id);
    }

    public boolean removeReview(long id){
        Optional<Review> found= reviewRepository.findById(id);
        if(found.isEmpty()) return false;
        reviewRepository.delete(found.get());
        return true;
    }
}
