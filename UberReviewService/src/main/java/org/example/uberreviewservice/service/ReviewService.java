package org.example.uberreviewservice.service;

import org.example.uberreviewservice.models.Review;
import org.example.uberreviewservice.repository.ReviewRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService implements CommandLineRunner {

    private ReviewRepository reviewrepository;
    //dependency injection
    public ReviewService(ReviewRepository reviewrepository){
        this.reviewrepository=reviewrepository;
    }

    public void run(String... args) throws Exception {
        System.out.println("***************");
        Review r = Review.builder().content("ride was good").rating(5.0).build();
        reviewrepository.save(r); //imnplemented by jparepository (as reviewrepository is extending it )
        List<Review> reviews= reviewrepository.findAll();
        for(Review review:reviews){
            System.out.println(review.getContent());
        }
    }
}
