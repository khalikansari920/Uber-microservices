package org.example.uberreviewservice.adapters;

import org.example.uberreviewservice.controller.ReviewController;
import org.example.uberreviewservice.dtos.ReviewResponseDto;
import org.example.uberreviewservice.models.Review;
import org.springframework.stereotype.Component;

@Component
public class CreateReviewResponseAdapterImp implements CreateReviewResponseAdapter{
    @Override
    public ReviewResponseDto convertReviewToReviewResponseDto(Review toConvert) {
         return ReviewResponseDto.builder()
                .id(toConvert.getId())
                .created_at(toConvert.getCreatedAt())
                .updated_at(toConvert.getUpdatedAt())
                .content(toConvert.getContent())
                .rating(toConvert.getRating())
                .bookingId(toConvert.getBooking().getId())
                .build();
    }
}
