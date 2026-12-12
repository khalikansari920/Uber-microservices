package org.example.uberreviewservice.adapters;

import org.example.uberreviewservice.dtos.ReviewResponseDto;
import org.example.uberreviewservice.models.Review;

public interface CreateReviewResponseAdapter {
    public ReviewResponseDto convertReviewToReviewResponseDto(Review toConvert);
}
