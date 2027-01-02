package org.example.uberbookingservice.dtos;

import lombok.*;
import org.example.uberentityservice.models.BookingStatus;
import org.example.uberentityservice.models.Driver;

import java.util.List;
import java.util.Optional;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BookingResponseDto {
    private Long bookingId;
    private BookingStatus bookingStatus;
    private Optional<Driver> driver;
}
