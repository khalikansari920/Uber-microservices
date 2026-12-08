package org.example.uberreviewservice.service;

import org.example.uberreviewservice.models.Booking;
import org.example.uberreviewservice.models.Review;
import org.example.uberreviewservice.repository.BookingRepository;
import org.example.uberreviewservice.repository.ReviewRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

@Service
public class ReviewService implements CommandLineRunner {

    private ReviewRepository review_repository;
    private BookingRepository booking_repository;

    //dependency injection
    public ReviewService(ReviewRepository reviewrepository , BookingRepository booking_repository){
        this.review_repository=reviewrepository;
        this.booking_repository=booking_repository;
    }

    public void run(String @NonNull ... args) throws Exception {
//        Review r= Review.builder()
//                .rating(4.0)
//                .content("ride was better")
//                .build();
//        Booking b= Booking.builder()
//                .review(r)
//                .build();
//
//        booking_repository.save(b);

    }
}
