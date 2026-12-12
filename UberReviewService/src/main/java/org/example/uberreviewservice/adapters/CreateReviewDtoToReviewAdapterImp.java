package org.example.uberreviewservice.adapters;

import org.example.uberreviewservice.dtos.CreateReviewDto;
import org.example.uberreviewservice.models.Booking;
import org.example.uberreviewservice.models.Review;
import org.example.uberreviewservice.repository.BookingRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class CreateReviewDtoToReviewAdapterImp implements CreateReviewDtoToReviewAdapter{

    private BookingRepository bookingRepository;

    public CreateReviewDtoToReviewAdapterImp(BookingRepository bookingRepository) {
        this.bookingRepository=bookingRepository;
    }
    @Override
    public Review convertDto(CreateReviewDto reviewDto) {
        Optional<Booking> b=bookingRepository.findById(reviewDto.getBookingId());
        return b.map(booking -> Review.builder()
                .booking(booking)
                .content(reviewDto.getContent())
                .rating(reviewDto.getRating())
                .build()).orElse(null);
    }
}
