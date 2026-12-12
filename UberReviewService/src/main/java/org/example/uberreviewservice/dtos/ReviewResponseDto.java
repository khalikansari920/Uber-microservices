package org.example.uberreviewservice.dtos;

import lombok.*;
import org.example.uberreviewservice.models.Booking;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Component
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReviewResponseDto {

    //used to send back the response

    private long id;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;
    private long bookingId;
    private String content;
    private double rating;
}
