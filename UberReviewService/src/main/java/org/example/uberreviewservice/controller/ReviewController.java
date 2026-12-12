package org.example.uberreviewservice.controller;

import org.example.uberreviewservice.adapters.CreateReviewDtoToReviewAdapterImp;
import org.example.uberreviewservice.adapters.CreateReviewResponseAdapterImp;
import org.example.uberreviewservice.dtos.CreateReviewDto;
import org.example.uberreviewservice.dtos.ReviewResponseDto;
import org.example.uberreviewservice.models.Review;
import org.example.uberreviewservice.service.ReviewService;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/reviews")
public class ReviewController {

    public CreateReviewDtoToReviewAdapterImp createReviewDtoToReviewAdapterImp;
    public ReviewService reviewService;
    public CreateReviewResponseAdapterImp createReviewResponseAdapterImp;

    public ReviewController(CreateReviewDtoToReviewAdapterImp createReviewDtoToReviewAdapterImp,
                            ReviewService reviewService,
                            CreateReviewResponseAdapterImp createReviewResponseAdapterImp){
        this.createReviewDtoToReviewAdapterImp=createReviewDtoToReviewAdapterImp;
        this.reviewService=reviewService;
        this.createReviewResponseAdapterImp=createReviewResponseAdapterImp;
    }
    @PostMapping
    public ResponseEntity<ReviewResponseDto> postReview(@RequestBody CreateReviewDto request){
        Review review=createReviewDtoToReviewAdapterImp.convertDto(request);
        if(review==null){
            return ResponseEntity.badRequest().build();
        }
        Review savedReview= reviewService.createReview(review);
        ReviewResponseDto response = createReviewResponseAdapterImp.convertReviewToReviewResponseDto(savedReview);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{reviewId}")
    public ResponseEntity<ReviewResponseDto> getReviews(@PathVariable long reviewId){
        Optional<Review> found = reviewService.returnReview(reviewId);
        if(found.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        ReviewResponseDto to_send=createReviewResponseAdapterImp.convertReviewToReviewResponseDto(found.get());
        return ResponseEntity.ok(to_send);
    }

    @DeleteMapping("/{reviewId}")
    public ResponseEntity<?> DeleteReview(@PathVariable long reviewId){
        boolean deleted= reviewService.removeReview(reviewId);
        if(!deleted){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
