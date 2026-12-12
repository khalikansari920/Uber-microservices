package org.example.uberreviewservice.dtos;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;


@Getter
@Setter
@Component
public class CreateReviewDto {
    private Long bookingId;
    private String content;
    private double rating;
}
